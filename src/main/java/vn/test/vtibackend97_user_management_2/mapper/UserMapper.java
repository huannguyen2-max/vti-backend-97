package vn.test.vtibackend97_user_management_2.mapper;

import org.mapstruct.Mapper;
import vn.test.vtibackend97_user_management_2.dto.request.CreateUserRequest;
import vn.test.vtibackend97_user_management_2.dto.response.UserResponse;
import vn.test.vtibackend97_user_management_2.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User fromCreate(CreateUserRequest createUserRequest);

    UserResponse from(User user);
}
