package clone.slack.service.workspace;

import clone.slack.dto.workspace.WorkspaceReqDto;
import clone.slack.dto.workspace.WorkspaceRespDto;

import java.util.List;
import java.util.UUID;

public interface WorkspaceService {

    List<WorkspaceRespDto> findAll();

    WorkspaceRespDto save(WorkspaceReqDto workspaceReqDto);

    WorkspaceRespDto findById(UUID workspaceId);

}
