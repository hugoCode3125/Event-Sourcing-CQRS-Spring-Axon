package ma.enset.eventsourcingcqrsspringaxon.query.repository;

import ma.enset.eventsourcingcqrsspringaxon.query.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}
