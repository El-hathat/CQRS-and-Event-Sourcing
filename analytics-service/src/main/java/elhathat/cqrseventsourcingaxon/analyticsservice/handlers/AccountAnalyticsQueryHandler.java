package elhathat.cqrseventsourcingaxon.analyticsservice.handlers;

import elhathat.cqrseventsourcingaxon.analyticsservice.entities.AccountAnalytics;
import elhathat.cqrseventsourcingaxon.analyticsservice.query.GetAllAccountAnalytics;
import elhathat.cqrseventsourcingaxon.analyticsservice.query.GetAllAccountAnalyticsByAccountId;
import elhathat.cqrseventsourcingaxon.analyticsservice.repositories.AccountAnalyticsRepository;
import elhathat.cqrseventsourcingaxon.commons.dtos.AccountStatement;
import elhathat.cqrseventsourcingaxon.query.entities.Account;
import elhathat.cqrseventsourcingaxon.query.entities.Operation;
import elhathat.cqrseventsourcingaxon.query.queries.GetAccountStatement;
import elhathat.cqrseventsourcingaxon.query.queries.GetAllAccounts;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@Transactional
@AllArgsConstructor
public class AccountAnalyticsQueryHandler {
    private AccountAnalyticsRepository accountAnalyticsRepository;

    @QueryHandler
    public List<AccountAnalytics> on(GetAllAccountAnalytics query){
        return accountAnalyticsRepository.findAll();
    }

    @QueryHandler
    public AccountAnalytics on(GetAllAccountAnalyticsByAccountId query){
        return accountAnalyticsRepository.findByAccountId(query.getAccountId());
    }
}
