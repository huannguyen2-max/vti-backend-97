package vn.test.vtibackend97_user_management_2.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSearchFilter {
    private String role;
    private Integer departmentId;
    private String keyword;
}
