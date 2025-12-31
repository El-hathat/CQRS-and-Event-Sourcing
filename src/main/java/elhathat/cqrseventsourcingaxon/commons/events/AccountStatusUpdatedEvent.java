package elhathat.cqrseventsourcingaxon.commons.events;

import elhathat.cqrseventsourcingaxon.commons.enums.AccountStatus;
public record AccountStatusUpdatedEvent(String accountId, AccountStatus fromStatus, AccountStatus toStatus) {
}
