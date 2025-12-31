package elhathat.cqrseventsourcingaxon.analyticsservice.repositories;

import elhathat.cqrseventsourcingaxon.analyticsservice.entities.AccountAnalytics;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountAnalyticsRepository extends JpaRepository<AccountAnalytics, Long> {
    AccountAnalytics findByAccountId(String accountId);
}
