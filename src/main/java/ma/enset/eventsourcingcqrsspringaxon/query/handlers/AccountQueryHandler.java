package ma.enset.eventsourcingcqrsspringaxon.query.handlers;

import ma.enset.eventsourcingcqrsspringaxon.query.entities.Account;
import ma.enset.eventsourcingcqrsspringaxon.query.queries.GetAccountQuery;
import ma.enset.eventsourcingcqrsspringaxon.query.repository.AccountOperationRepository;
import ma.enset.eventsourcingcqrsspringaxon.query.repository.AccountRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AccountQueryHandler {
    private AccountRepository accountRepository;
    private AccountOperationRepository accountOperationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, AccountOperationRepository accountOperationRepository) {
        this.accountRepository = accountRepository;
        this.accountOperationRepository = accountOperationRepository;
    }

    @QueryHandler
    public List<Account> on (GetAccountQuery query) {
        return accountRepository.findAll();
    }
}
