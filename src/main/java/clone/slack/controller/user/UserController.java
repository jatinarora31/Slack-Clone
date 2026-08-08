package clone.slack.controller.user;

import clone.slack.dto.user.UserReqDto;
import clone.slack.entity.common.ApiResponse;
import clone.slack.entity.user.User;
import clone.slack.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Get all users
    @GetMapping
    public ResponseEntity<ApiResponse<List<User>>> findAll(){
        return ResponseEntity
                .ok(ApiResponse.success(userService.findAll()));
    }

    // Add user
    @PostMapping
    public ResponseEntity<ApiResponse<User>> addUser(@RequestBody UserReqDto userReq) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(userService.save(userReq)));
    }

    // Find user
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<User>> findById(@PathVariable("userId") UUID userId){
        return ResponseEntity
                .ok(ApiResponse.success(userService.findById(userId)));
    }

}
