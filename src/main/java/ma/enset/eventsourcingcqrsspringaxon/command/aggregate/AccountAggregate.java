package ma.enset.eventsourcingcqrsspringaxon.command.aggregate;

import lombok.extern.slf4j.Slf4j;
import ma.enset.eventsourcingcqrsspringaxon.command.commands.AddAccountCommand;
import ma.enset.eventsourcingcqrsspringaxon.enums.AccountStatus;
import ma.enset.eventsourcingcqrsspringaxon.events.AccountCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String id;
    private double balance;
    private String currency;
    private AccountStatus status;

    public AccountAggregate() {}

    @CommandHandler
    public  AccountAggregate(AddAccountCommand command) {
        log.info("AddCommandt received");
        if (command.getInitialBalance()<0) throw  new IllegalArgumentException("Initial balance cannot be negative");
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.getId(),
                command.getInitialBalance(),
                command.getCurrency(),
                AccountStatus.CREATED
        ));
    }
    @EventSourcingHandler
    public  void on(AccountCreatedEvent event) {
        log.info("AccountCreated event occured");
        this.id = event.getId();
        this.balance = event.getBalance();
        this.currency = event.getCurrency();
        this.status = event.getStatus();
    }

}
