package clone.slack.dtomapping;

import clone.slack.dto.channel.ChannelDto;
import clone.slack.entity.channel.Channel;
import clone.slack.entity.user.User;
import clone.slack.entity.workspace.WorkSpace;
import clone.slack.enums.ChannelType;
import clone.slack.repository.user.UserRepository;
import clone.slack.repository.workspace.WorkspaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ChannelDtoMapping {

    public ChannelDtoMapping() {}

    private UserRepository userRepository;
    private WorkspaceRepository workspaceRepository;
    @Autowired
    public ChannelDtoMapping(UserRepository userRepository, WorkspaceRepository workspaceRepository) {
        this.userRepository = userRepository;
        this.workspaceRepository = workspaceRepository;
    }

    public Channel channelDtoToChannel(ChannelDto channelDto) {
        System.out.println("service"+channelDto.getOwnerId()+" --- "+channelDto.getOwnerId().getClass()+"---"+channelDto.getWorkspaceId());
        User user = userRepository.findById(UUID.fromString(channelDto.getOwnerId())).orElseThrow(() -> new RuntimeException("User not found"));
        WorkSpace workSpace = workspaceRepository.findById(UUID.fromString(channelDto.getWorkspaceId())).orElseThrow(() -> new RuntimeException("Workspace not found"));
        Channel channel = new Channel();
        channel.setName(channelDto.getName());
        channel.setDescription(channelDto.getDescription());
        channel.setType(ChannelType.valueOf(channelDto.getType().toString().toUpperCase()));
        channel.setOwner(user);
        channel.setWorkSpace(workSpace);
        return channel;
    }

    public ChannelDto channelToChannelDto(Channel channel) {
        ChannelDto channelDto = new ChannelDto();
        channelDto.setName(channel.getName());
        channelDto.setDescription(channel.getDescription());
        channelDto.setType(channel.getType());
        channelDto.setOwnerId(String.valueOf(channel.getOwner().getId()));
        channelDto.setWorkspaceId(String.valueOf(channel.getWorkSpace().getId()));
        return channelDto;
    }
}
