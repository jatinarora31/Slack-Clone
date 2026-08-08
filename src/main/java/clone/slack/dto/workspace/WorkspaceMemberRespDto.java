package clone.slack.dto.workspace;

import clone.slack.entity.channel.Channel;
import clone.slack.entity.user.User;
import lombok.Data;

import java.util.List;

@Data
public class WorkspaceMemberRespDto {

    private List<User> users;
    private List<Channel> channels;
    private int noOfUsers;


}
