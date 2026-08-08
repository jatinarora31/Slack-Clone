package clone.slack.service.user;

import clone.slack.dto.user.UserReqDto;
import clone.slack.entity.user.User;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // Get all users
    List<User> findAll();

    // Add user
    User save(UserReqDto userReqDto);

    // Find user
    User findById(UUID userId);

}
