package elhathat.cqrseventsourcingaxon.query.handlers;

import elhathat.cqrseventsourcingaxon.commons.dtos.AccountStatement;
import elhathat.cqrseventsourcingaxon.query.dtos.AccountEvent;
import elhathat.cqrseventsourcingaxon.query.entities.Account;
import elhathat.cqrseventsourcingaxon.query.entities.Operation;
import elhathat.cqrseventsourcingaxon.query.queries.GetAccountStatement;
import elhathat.cqrseventsourcingaxon.query.queries.GetAllAccounts;
import elhathat.cqrseventsourcingaxon.query.queries.WatchEventQuery;
import elhathat.cqrseventsourcingaxon.query.repository.AccountRepository;
import elhathat.cqrseventsourcingaxon.query.repository.OperationRepository;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class AccountQueryHandler {
    private AccountRepository accountRepository;
    private OperationRepository operationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }
    @QueryHandler
    public List<Account> on(GetAllAccounts query){
        return accountRepository.findAll();
    }

    @QueryHandler
    public AccountStatement on(GetAccountStatement query){
        Account account = accountRepository.findById(query.getAccountId()).get();
        List<Operation> operations = operationRepository.findByAccountId(query.getAccountId());
        return new AccountStatement(account, operations);
    }

    @QueryHandler
    public AccountEvent on(WatchEventQuery query){
        return AccountEvent.builder().build();
    }


}
