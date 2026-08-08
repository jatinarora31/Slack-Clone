package clone.slack.controller.workspace;

import clone.slack.dto.workspace.WorkspaceReqDto;
import clone.slack.dto.workspace.WorkspaceRespDto;
import clone.slack.entity.common.ApiResponse;
import clone.slack.service.workspace.WorkspaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/workspaces")
public class WorkspaceController {

    @Autowired
    private WorkspaceService workspaceService;

    // Get all workspaces
    @GetMapping
    public ResponseEntity<ApiResponse<List<WorkspaceRespDto>>> findAll(){
        return ResponseEntity
                .ok(ApiResponse.success(workspaceService.findAll()));
    }

    // Create new workspace
    @PostMapping
    public ResponseEntity<ApiResponse<WorkspaceRespDto>> addWorkspace(@RequestBody WorkspaceReqDto workspaceReqDto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(workspaceService.save(workspaceReqDto)));
    }

    // Find workspace
    @GetMapping("/{workspaceId}")
    public ResponseEntity<ApiResponse<WorkspaceRespDto>> findWorkspaceById(@PathVariable("workspaceId") UUID workspaceId){
        return ResponseEntity
                .ok(ApiResponse.success(workspaceService.findById(workspaceId)));
    }

}
