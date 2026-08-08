package clone.slack.service.workspace;

import clone.slack.dtomapping.WorkspaceDtoMapping;
import clone.slack.dto.workspace.WorkspaceReqDto;
import clone.slack.dto.workspace.WorkspaceRespDto;
import clone.slack.entity.user.User;
import clone.slack.entity.workspace.WorkSpace;
import clone.slack.exception.WorkspaceNotFound;
import clone.slack.repository.user.UserRepository;
import clone.slack.repository.workspace.WorkspaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class WorkspaceServiceImpl implements WorkspaceService {

    @Autowired
    private WorkspaceRepository workspaceRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private WorkspaceDtoMapping mapper;

    // Get all workspaces
    @Override
    public List<WorkspaceRespDto> findAll() {
        return workspaceRepository.findAll()
                .stream()
                .map(mapper::workspaceToWorkspaceRespDto)
                .collect(Collectors.toList());
    }

    // Create new workspace
    @Override
    public WorkspaceRespDto save(WorkspaceReqDto workspaceReqDto) {
        User user = userRepository.findById(UUID.fromString(workspaceReqDto.getOwnerId())).orElse(null);
        return mapper.workspaceToWorkspaceRespDto(workspaceRepository.save(mapper.workspaceDtoToWorkSpace(workspaceReqDto, user)));
    }

    // Find workspace
    @Override
    public WorkspaceRespDto findById(UUID workspaceId) {
        WorkSpace workspace = workspaceRepository.findById(workspaceId).orElse(null);
        if(workspace == null) {
            throw new WorkspaceNotFound("Workspace not present with this id");
        }
        return mapper.workspaceToWorkspaceRespDto(workspace);
    }
}
