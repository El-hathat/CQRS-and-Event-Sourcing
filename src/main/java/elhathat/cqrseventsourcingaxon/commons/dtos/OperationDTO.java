package elhathat.cqrseventsourcingaxon.commons.dtos;

import elhathat.cqrseventsourcingaxon.query.entities.OperationType;
import lombok.*;

import java.time.Instant;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OperationDTO {
    private Long id;
    private Instant date;
    private double amount;
    private OperationType type;
    private String accountId;
}
