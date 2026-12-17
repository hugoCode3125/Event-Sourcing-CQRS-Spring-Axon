package ma.enset.eventsourcingcqrsspringaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ma.enset.eventsourcingcqrsspringaxon.enums.AccountStatus;
@Getter
@AllArgsConstructor
public class AccountCreatedEvent {
    private String id;
    private double balance;
    private String currency;
    private AccountStatus status;
}
