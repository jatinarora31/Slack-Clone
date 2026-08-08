package clone.slack.service.channel;

import clone.slack.dto.channel.ChannelDto;

import java.util.List;
import java.util.UUID;

public interface ChannelService {

    // Get all Channels
    List<ChannelDto> findAll();

    // Add Channel
    ChannelDto save(ChannelDto channelDto);

    // Get all Channels of Workspace
    List<ChannelDto> getAllChannelsOfWorkspace(UUID workspaceId);

}
