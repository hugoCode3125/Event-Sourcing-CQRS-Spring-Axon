package ma.enset.eventsourcingcqrsspringaxon.query.controllers;

import ma.enset.eventsourcingcqrsspringaxon.query.entities.Account;
import ma.enset.eventsourcingcqrsspringaxon.query.queries.GetAccountQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query")
public class AccountQueryController {
    private QueryGateway queryGateway;

    public AccountQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }
    @GetMapping("")
    public CompletableFuture<List<Account>> getAccounts() {
        CompletableFuture<List<Account>> response = queryGateway.query(
                new GetAccountQuery(), ResponseTypes.multipleInstancesOf(Account.class));
        return response;
    }
}
