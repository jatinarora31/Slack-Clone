package clone.slack.dtomapping;

import clone.slack.dto.user.UserReqDto;
import clone.slack.entity.user.User;

public class UserDtoMapping {

    public static User UserReqDtoToUser(UserReqDto userReqDto) {
        User user = new User();
        user.setName(userReqDto.getName());
        user.setEmail(userReqDto.getEmail());
        user.setPassword(userReqDto.getPassword());
        return user;
    }


}
