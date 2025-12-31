package elhathat.cqrseventsourcingaxon.commons.events;

import elhathat.cqrseventsourcingaxon.commons.enums.AccountStatus;

public record AccountCreatedEvent(String accountId, double initialBalance, String currency, AccountStatus accountStatus) {
}
