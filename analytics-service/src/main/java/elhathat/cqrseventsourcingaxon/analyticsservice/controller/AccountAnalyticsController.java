package elhathat.cqrseventsourcingaxon.analyticsservice.controller;

import elhathat.cqrseventsourcingaxon.analyticsservice.entities.AccountAnalytics;
import elhathat.cqrseventsourcingaxon.analyticsservice.query.GetAllAccountAnalytics;
import elhathat.cqrseventsourcingaxon.analyticsservice.query.GetAllAccountAnalyticsByAccountId;
import elhathat.cqrseventsourcingaxon.query.dtos.AccountEvent;
import elhathat.cqrseventsourcingaxon.query.queries.WatchEventQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.queryhandling.SubscriptionQueryResult;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@AllArgsConstructor
@Slf4j
public class AccountAnalyticsController {
    private QueryGateway queryGateway;


    @GetMapping("/query/AccountAnalytics")
    public CompletableFuture<List<AccountAnalytics>> getAllAccountAnalytics(){
        return queryGateway.query(new GetAllAccountAnalytics(), ResponseTypes.multipleInstancesOf(AccountAnalytics.class));
    }

    @GetMapping("/query/AccountAnalytics/{accountId}")
    public CompletableFuture<AccountAnalytics> getAllAccountAnalyticsById(@PathVariable String accountId){
        return queryGateway.query(new GetAllAccountAnalyticsByAccountId(accountId), ResponseTypes.instanceOf(AccountAnalytics.class));
    }

    @GetMapping(value = "/query/AccountAnalytics/{accountId}/watch", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<AccountAnalytics> watch(@PathVariable String accountId){
        SubscriptionQueryResult<AccountAnalytics, AccountAnalytics> result = queryGateway.subscriptionQuery(new GetAllAccountAnalyticsByAccountId(accountId),
                ResponseTypes.instanceOf(AccountAnalytics.class),
                ResponseTypes.instanceOf(AccountAnalytics.class)
        );
        return result.initialResult().concatWith(result.updates());
    }
}
