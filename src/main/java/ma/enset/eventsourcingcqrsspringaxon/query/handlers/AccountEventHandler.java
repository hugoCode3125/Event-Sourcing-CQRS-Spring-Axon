package ma.enset.eventsourcingcqrsspringaxon.query.handlers;

import lombok.extern.slf4j.Slf4j;
import ma.enset.eventsourcingcqrsspringaxon.events.AccountCreatedEvent;
import ma.enset.eventsourcingcqrsspringaxon.query.entities.Account;
import ma.enset.eventsourcingcqrsspringaxon.query.repository.AccountOperationRepository;
import ma.enset.eventsourcingcqrsspringaxon.query.repository.AccountRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AccountEventHandler {
    private AccountRepository accountRepository;
    private AccountOperationRepository accountOperationRepository;

    public AccountEventHandler(AccountRepository accountRepository, AccountOperationRepository accountOperationRepository) {
        this.accountRepository = accountRepository;
        this.accountOperationRepository = accountOperationRepository;
    }

    @EventHandler
    public void on (AccountCreatedEvent event, EventMessage message) {
        log.info("Query side AccountCreatedEvent");
        Account account = Account.builder()
                .id(event.getId())
                .balance(event.getBalance())
                .createdAt(message.getTimestamp())
                .currency(event.getCurrency())
                .status(event.getStatus())
                .build();
        accountRepository.save(account);
    }
}
