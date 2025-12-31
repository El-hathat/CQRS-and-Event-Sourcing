package elhathat.cqrseventsourcingaxon.analyticsservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@Getter @Setter
public class AccountAnalytics {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accountId;
    private Double balance;
    private Double totalCredit;
    private Double totalDebit;
    private int totalNumberOfCredits;
    private int totalNumberOfDebits;
}
