package elhathat.cqrseventsourcingaxon.commons.dtos;


import elhathat.cqrseventsourcingaxon.commons.enums.AccountStatus;

public record UpdateAccountStatusDTO(String accountId, AccountStatus accountStatus) {
}
