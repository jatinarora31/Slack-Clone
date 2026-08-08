package clone.slack.dtomapping;

import clone.slack.dto.workspace.WorkspaceReqDto;
import clone.slack.dto.workspace.WorkspaceRespDto;
import clone.slack.entity.user.User;
import clone.slack.entity.workspace.WorkSpace;
import org.springframework.stereotype.Component;

@Component
public class WorkspaceDtoMapping {

    public WorkSpace workspaceDtoToWorkSpace(WorkspaceReqDto workSpaceReqDto, User user) {
        WorkSpace workSpace = new WorkSpace();
        workSpace.setName(workSpaceReqDto.getName());
        workSpace.setDescription(workSpaceReqDto.getDescription());
        workSpace.setOwner(user);
        workSpace.setSlug(workSpaceReqDto.getSlug());
        return workSpace;
    }

    public WorkspaceRespDto workspaceToWorkspaceRespDto(WorkSpace workSpace) {
        WorkspaceRespDto workspaceRespDto = new WorkspaceRespDto();
        workspaceRespDto.setWorkspaceId(workSpace.getId());
        workspaceRespDto.setName(workSpace.getName());
        workspaceRespDto.setDescription(workSpace.getDescription());
        workspaceRespDto.setSlug(workSpace.getSlug());
        workspaceRespDto.setOwnerId(String.valueOf(workSpace.getOwner().getId()));
        return workspaceRespDto;
    }

}
