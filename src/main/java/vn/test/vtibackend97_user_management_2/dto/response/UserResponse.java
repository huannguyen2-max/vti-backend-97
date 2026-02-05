package vn.test.vtibackend97_user_management_2.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {
    private Integer id;
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String role;
    private Integer departmentId;
    private String departmentName;
}
