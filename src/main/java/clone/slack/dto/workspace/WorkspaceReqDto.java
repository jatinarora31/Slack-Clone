package clone.slack.dto.workspace;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkspaceReqDto {

    private String name;
    private String description;
    private String slug;
    private String ownerId;

}
