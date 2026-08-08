package clone.slack.dtomapping;

import clone.slack.dto.workspace.WorkspaceMemberReqDto;
import clone.slack.entity.user.User;
import clone.slack.entity.workspace.WorkSpace;
import clone.slack.entity.workspace.WorkspaceMember;
import clone.slack.repository.user.UserRepository;
import clone.slack.repository.workspace.WorkspaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WorkspaceMemberDtoMapping {

    private WorkspaceRepository workspaceRepository;
    private UserRepository userRepository;

    @Autowired
    public WorkspaceMemberDtoMapping(WorkspaceRepository workspaceRepository, UserRepository userRepository) {
        this.workspaceRepository = workspaceRepository;
        this.userRepository = userRepository;
    }

    public WorkspaceMember workspaceMemberReqDtoToWorkspaceMember(WorkspaceMemberReqDto workspaceMemberReqDto) {
        WorkspaceMember workspaceMember = new WorkspaceMember();
        WorkSpace workspace = workspaceRepository.findById(workspaceMemberReqDto.getWorkspaceId()).orElseThrow(() -> new RuntimeException("workspace not found"));
        User user = userRepository.findById(workspaceMemberReqDto.getUserId()).orElseThrow(() -> new RuntimeException("user not found"));
        workspaceMember.setWorkspace(workspace);
        workspaceMember.setUser(user);
        return workspaceMember;
    }

}
