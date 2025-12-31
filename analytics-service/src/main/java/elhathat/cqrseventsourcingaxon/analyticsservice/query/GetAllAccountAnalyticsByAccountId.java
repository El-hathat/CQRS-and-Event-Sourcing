package elhathat.cqrseventsourcingaxon.analyticsservice.query;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor @NoArgsConstructor
public class GetAllAccountAnalyticsByAccountId {
    private String accountId;

}
