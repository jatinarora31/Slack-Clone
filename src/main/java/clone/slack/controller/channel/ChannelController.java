package clone.slack.controller.channel;

import clone.slack.dto.channel.ChannelDto;
import clone.slack.entity.common.ApiResponse;
import clone.slack.service.channel.ChannelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class ChannelController {

    @Autowired
    private ChannelService channelService;

    // Get all Channels
    @GetMapping("/channels")
    public ResponseEntity<ApiResponse<List<ChannelDto>>> findAll(){
        return ResponseEntity
                .ok(ApiResponse.success(channelService.findAll()));
    }

    // Create Channel
    @PostMapping("/channels")
    public ResponseEntity<ApiResponse<ChannelDto>> createWorkspace(@RequestBody ChannelDto channelDto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(channelService.save(channelDto)));
    }

    // Get all Channels in Workspace
    @GetMapping("/{workspaceId}/channels")
    public ResponseEntity <ApiResponse<List<ChannelDto>>> getAllChannelsOfWorkspace(@PathVariable UUID workspaceId){
        return ResponseEntity
                .ok(ApiResponse.success(channelService.getAllChannelsOfWorkspace(workspaceId)));
    }



}
