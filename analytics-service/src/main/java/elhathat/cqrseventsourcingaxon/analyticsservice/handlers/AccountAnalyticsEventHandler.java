package elhathat.cqrseventsourcingaxon.analyticsservice.handlers;

import elhathat.cqrseventsourcingaxon.analyticsservice.entities.AccountAnalytics;
import elhathat.cqrseventsourcingaxon.analyticsservice.query.GetAllAccountAnalyticsByAccountId;
import elhathat.cqrseventsourcingaxon.analyticsservice.repositories.AccountAnalyticsRepository;
import elhathat.cqrseventsourcingaxon.commons.events.AccountCreatedEvent;
import elhathat.cqrseventsourcingaxon.commons.events.AccountCreditedEvent;
import elhathat.cqrseventsourcingaxon.commons.events.AccountDebitedEvent;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryHandler;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@Transactional
@AllArgsConstructor
public class AccountAnalyticsEventHandler {
    private AccountAnalyticsRepository accountAnalyticsRepository;
    private QueryUpdateEmitter queryUpdateEmitter;

    @EventHandler
    public void on(AccountCreatedEvent event){
        log.info("################# AccountCreatedEvent ################");
        AccountAnalytics accountAnalytics = AccountAnalytics.builder()
                .accountId(event.accountId())
                .totalCredit(0.0)
                .totalDebit(0.0)
                .balance(event.initialBalance())
                .totalNumberOfCredits(0)
                .totalNumberOfDebits(0)
                .build();
        accountAnalyticsRepository.save(accountAnalytics);
    }

    @EventHandler
    public void on(AccountDebitedEvent event){
        log.info("################# AccountDebitedEvent ################");
        AccountAnalytics accountAnalytics = accountAnalyticsRepository.findByAccountId(event.accountId());
        accountAnalytics.setTotalDebit(accountAnalytics.getTotalDebit()+event.amount());
        accountAnalytics.setTotalNumberOfDebits(accountAnalytics.getTotalNumberOfDebits()+1);
        accountAnalytics.setBalance(accountAnalytics.getBalance()-event.amount());
        accountAnalyticsRepository.save(accountAnalytics);
        queryUpdateEmitter.emit(GetAllAccountAnalyticsByAccountId.class,
                queryUpdate -> queryUpdate.getAccountId().equals(accountAnalytics.getAccountId()),
                accountAnalytics);
    }


    @EventHandler
    public void on(AccountCreditedEvent event){
        log.info("################# AccountCreditedEvent ################");
        AccountAnalytics accountAnalytics = accountAnalyticsRepository.findByAccountId(event.accountId());
        accountAnalytics.setTotalCredit(accountAnalytics.getTotalCredit()+event.amount());
        accountAnalytics.setTotalNumberOfCredits(accountAnalytics.getTotalNumberOfCredits()+1);
        accountAnalytics.setBalance(accountAnalytics.getBalance()+event.amount());
        accountAnalyticsRepository.save(accountAnalytics);
        queryUpdateEmitter.emit(GetAllAccountAnalyticsByAccountId.class,
                queryUpdate -> queryUpdate.getAccountId().equals(accountAnalytics.getAccountId()),
                accountAnalytics);
    }
}
