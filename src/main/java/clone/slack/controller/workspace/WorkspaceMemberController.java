package clone.slack.controller.workspace;

import clone.slack.dto.workspace.WorkspaceMemberReqDto;
import clone.slack.entity.common.ApiResponse;
import clone.slack.entity.workspace.WorkspaceMember;
import clone.slack.service.workspace.WorkspaceMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class WorkspaceMemberController {

    @Autowired
    private WorkspaceMemberService workspaceMemberService;

    // Get all Workspace Members
    @GetMapping("/workspace_members/{workspaceId}")
    public ResponseEntity<ApiResponse<List<WorkspaceMember>>> getAllWorkspaceMember(@PathVariable UUID workspaceId) {
        return ResponseEntity.ok(ApiResponse.success(workspaceMemberService.findAllWorkspaceMembers(workspaceId)));
    }

    // Add Workspace Member
    @PostMapping("/workspace_members")
    public ResponseEntity<ApiResponse<WorkspaceMember>> addWorkspaceMember(@RequestBody WorkspaceMemberReqDto workspaceMemberReqDto) {
        return ResponseEntity.ok(ApiResponse.success(workspaceMemberService.addWorkspaceMember(workspaceMemberReqDto)));
    }

}
