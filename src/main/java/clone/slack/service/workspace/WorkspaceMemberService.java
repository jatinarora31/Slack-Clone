package clone.slack.service.workspace;

import clone.slack.dto.workspace.WorkspaceMemberReqDto;
import clone.slack.entity.workspace.WorkspaceMember;

import java.util.List;
import java.util.UUID;

public interface WorkspaceMemberService {

    // Get all Workspace Members
    List<WorkspaceMember> findAllWorkspaceMembers(UUID workspaceId);

    WorkspaceMember addWorkspaceMember(WorkspaceMemberReqDto workspaceMemberReqDto);

}
