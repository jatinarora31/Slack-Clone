package clone.slack.service.user;

import clone.slack.dtomapping.UserDtoMapping;
import clone.slack.dto.user.UserReqDto;
import clone.slack.entity.user.User;
import clone.slack.exception.EmailAlreadyExistsException;
import clone.slack.exception.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import clone.slack.repository.user.UserRepository;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    // Get all users
    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    // Add user
    @Override
    public User save(UserReqDto userReqDto) {
        if(userRepository.findByEmail(userReqDto.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("Email already exists");
        }
        return userRepository.save(UserDtoMapping.UserReqDtoToUser(userReqDto));
    }

    // Find user
    @Override
    public User findById(UUID userId) {
        User user = userRepository.findById(userId).orElse(null);
        if(user == null) {
            throw new UserNotFoundException("User not found");
        }
        return user;
    }
}
