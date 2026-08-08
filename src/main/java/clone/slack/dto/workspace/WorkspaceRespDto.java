package clone.slack.dto.workspace;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class WorkspaceRespDto {

    private UUID workspaceId;
    private String name;
    private String description;
    private String slug;
    private String ownerId;

}
