package clone.slack.service.workspace;

import clone.slack.dtomapping.WorkspaceMemberDtoMapping;
import clone.slack.dto.workspace.WorkspaceMemberReqDto;
import clone.slack.entity.workspace.WorkspaceMember;
import clone.slack.repository.workspace.WorkspaceMemberRepository;
import clone.slack.repository.workspace.WorkspaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WorkspaceMemberServiceImpl implements WorkspaceMemberService {

    @Autowired
    private WorkspaceMemberRepository workspaceMemberRepository;
    @Autowired
    private WorkspaceRepository workspaceRepository;
    @Autowired
    private WorkspaceMemberDtoMapping workspaceMemberDtoMapper;

    public List<WorkspaceMember> findAllWorkspaceMembers(UUID workspaceId) {
        return workspaceMemberRepository.findByWorkspaceId(workspaceId);
    }

    @Override
    public WorkspaceMember addWorkspaceMember(WorkspaceMemberReqDto workspaceMemberReqDto) {
        return workspaceMemberRepository.save(workspaceMemberDtoMapper.workspaceMemberReqDtoToWorkspaceMember(workspaceMemberReqDto));
    }


}
