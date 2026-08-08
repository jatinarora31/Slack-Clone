package clone.slack.service.channel;

import clone.slack.dtomapping.ChannelDtoMapping;
import clone.slack.dto.channel.ChannelDto;
import clone.slack.repository.channel.ChannelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ChannelServiceImpl implements ChannelService {

    @Autowired
    private ChannelRepository channelRepository;
    @Autowired
    private ChannelDtoMapping channelDtoMapping;

    @Override
    public List<ChannelDto> findAll() {
        return channelRepository.findAll()
                .stream()
                .map(channelDtoMapping::channelToChannelDto)
                .collect(Collectors.toList());
    }

    @Override
    public ChannelDto save(ChannelDto channelDto) {
        return channelDtoMapping.channelToChannelDto(channelRepository.save(channelDtoMapping.channelDtoToChannel(channelDto)));
    }

    @Override
    public List<ChannelDto> getAllChannelsOfWorkspace(UUID workspaceId) {
        return channelRepository.findByWorkSpaceId(workspaceId)
                .stream()
                .map(channelDtoMapping::channelToChannelDto)
                .collect(Collectors.toList());
    }

}
