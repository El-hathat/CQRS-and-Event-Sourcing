package elhathat.cqrseventsourcingaxon.query.repository;

import elhathat.cqrseventsourcingaxon.query.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}
