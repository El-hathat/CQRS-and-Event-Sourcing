package elhathat.cqrseventsourcingaxon.commons.events;

public record AccountCreditedEvent(String accountId, double amount) {
}
