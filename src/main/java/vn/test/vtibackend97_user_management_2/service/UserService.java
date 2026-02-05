package vn.test.vtibackend97_user_management_2.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.test.vtibackend97_user_management_2.dto.request.ChangePasswordDto;
import vn.test.vtibackend97_user_management_2.dto.request.CreateUserRequest;
import vn.test.vtibackend97_user_management_2.dto.request.UpdateUserRequest;
import vn.test.vtibackend97_user_management_2.dto.request.UserSearchFilter;
import vn.test.vtibackend97_user_management_2.dto.response.UserResponse;
import vn.test.vtibackend97_user_management_2.entity.User;

import java.util.List;

public interface UserService {
    Page<UserResponse> getAllUserFromService(Pageable pageable);

    User findUserById(Integer id);

    List<User> findUsersByFirstName(String firstName);

    List<User> search(String firstName, String lastName);

    List<User> search(UserSearchFilter userSearchFilter);

    User create(CreateUserRequest createUserRequest);

    User update(Integer id, UpdateUserRequest updateUserRequest);

    Boolean delete(Integer id);

    Boolean changePassword(ChangePasswordDto passwordDto);
}
