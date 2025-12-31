package elhathat.cqrseventsourcingaxon.commons.dtos;

import elhathat.cqrseventsourcingaxon.query.entities.Account;
import elhathat.cqrseventsourcingaxon.query.entities.Operation;
import lombok.AllArgsConstructor;
import lombok.Getter;


import java.util.List;
@AllArgsConstructor @Getter
public class AccountStatement {
    private Account account;
    private List<Operation> operations;
}
