package clone.slack.dto.channel;

import clone.slack.enums.ChannelType;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ChannelDto {

    private String name;
    private String description;
    private String workspaceId;
    private String ownerId;
    private ChannelType type;

}
