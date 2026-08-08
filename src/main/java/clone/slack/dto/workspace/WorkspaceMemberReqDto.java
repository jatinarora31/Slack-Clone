package clone.slack.dto.workspace;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class WorkspaceMemberReqDto {

    private UUID workspaceId;
    private UUID userId;

}
