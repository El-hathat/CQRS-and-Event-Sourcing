package elhathat.cqrseventsourcingaxon.commons.events;

public record AccountDebitedEvent(String accountId, double amount) {
}
