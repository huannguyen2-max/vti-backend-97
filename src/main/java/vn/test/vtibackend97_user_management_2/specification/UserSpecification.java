package vn.test.vtibackend97_user_management_2.specification;

import org.springframework.data.jpa.domain.Specification;
import vn.test.vtibackend97_user_management_2.entity.User;

public class UserSpecification {

    public static Specification<User> firstNameLike(String firstName) {
        return ((root, query, builder) -> {
            return builder.like(builder.lower(root.get("firstName")), "%" + firstName.toLowerCase() + "%");
        });
    }

    public static Specification<User> lastNameLike(String lastName) {
        return ((root, query, builder) -> {
            return builder.like(builder.lower(root.get("lastName")), "%" + lastName.toLowerCase() + "%");
        });

        //  "ADMIN" => "AD"
    }

    public static Specification<User> roleEqual(String role) {
        return ((root, query, builder) -> {
            return builder.equal(builder.lower(root.get("role")), role.toLowerCase());
        });
    }

    public static Specification<User> departmentEqual(Integer departmentId) {
        return ((root, query, builder) -> {
            return builder.equal(builder.lower(root.get("departmentId")), departmentId);
        });
    }

    public static Specification<User> keywordLike(String keyword) {
        return ((root, query, builder) -> {
            return builder.or(
                    builder.like(builder.lower(root.get("firstName")), "%" + keyword.toLowerCase() + "%"),
                    builder.like(builder.lower(root.get("lastName")), "%" + keyword.toLowerCase() + "%"),
                    builder.like(builder.lower(root.get("username")), "%" + keyword.toLowerCase() + "%")
            );
        });
    }

    // select * from users where role = 'ADMIN' AND department_id = 1 AND (first_name like '%h%' OR last_name like '%h%' OR username like '%h%')
}
