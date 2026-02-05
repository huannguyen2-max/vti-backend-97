package vn.test.vtibackend97_user_management_2.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.test.vtibackend97_user_management_2.dto.request.ChangePasswordDto;
import vn.test.vtibackend97_user_management_2.dto.request.CreateUserRequest;
import vn.test.vtibackend97_user_management_2.dto.request.UpdateUserRequest;
import vn.test.vtibackend97_user_management_2.dto.request.UserSearchFilter;
import vn.test.vtibackend97_user_management_2.dto.response.UserResponse;
import vn.test.vtibackend97_user_management_2.entity.Department;
import vn.test.vtibackend97_user_management_2.entity.User;
import vn.test.vtibackend97_user_management_2.exception.BusinessException;
import vn.test.vtibackend97_user_management_2.mapper.UserMapper;
import vn.test.vtibackend97_user_management_2.repository.DepartmentRepository;
import vn.test.vtibackend97_user_management_2.repository.UserRepository;
import vn.test.vtibackend97_user_management_2.service.UserService;
import vn.test.vtibackend97_user_management_2.specification.UserSpecification;

import java.util.*;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Page<UserResponse> getAllUserFromService(Pageable pageable) {
        Page<User> userPage = userRepository.findAll(pageable);

        List<User> userList = userPage.getContent();
        List<UserResponse> userResponses = new ArrayList<>();

        Set<Integer> departmentIds = new HashSet<>();
        Map<Integer, String> departmentMap = new HashMap<>();
        for (User user : userList) {
            if (user.getDepartmentId() != null) {
                departmentIds.add(user.getDepartmentId());
            }
        }

        if (!departmentIds.isEmpty()) {
            List<Department> departments = departmentRepository.findAllById(departmentIds);
            for (Department department : departments) {
                departmentMap.put(department.getId(), department.getName());
            }
        }


        for (User user : userList) {
            UserResponse userResponse = userMapper.from(user);

            if (user.getDepartmentId() != null) {
                userResponse.setDepartmentName(departmentMap.get(user.getDepartmentId()));
            }
            userResponses.add(userResponse);
        }
        return new PageImpl<>(userResponses, pageable, userPage.getTotalElements());

    }

    @Override
    public User findUserById(Integer id) {
        Optional<User> existedUser = userRepository.findById(id);
        if (existedUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        return existedUser.get();
    }

    @Override
    public List<User> findUsersByFirstName(String firstName) {
        return userRepository.findByFirstNameContainingIgnoreCase(firstName);
    }

    @Override
    public List<User> search(String firstName, String lastName) {
        // specification
//        Specification<User> spec = Specification.where(null);
//        Specification<User> spec = Specification.where((root, query, cb) -> null);
        Specification<User> spec = Specification.where((Specification<User>) null);

        // select * from users where  last_name = ?2

        if (firstName != null) {
            spec = spec.and(UserSpecification.firstNameLike(firstName));
        }

        if (lastName != null) {
            spec = spec.and(UserSpecification.lastNameLike(lastName));
        }

        return userRepository.findAll(spec);


//        if (firstName == null && lastName == null) {
//            return userRepository.findAll();
//        } else if (firstName != null && lastName == null) {
//            return userRepository.findByFirstNameContainingIgnoreCase(firstName);
//        } else if (firstName == null && lastName != null) {
//            return userRepository.findByLastNameContainingIgnoreCase(lastName);
//        } else {
//            // cả firstName và lastName cùng khác null
//            return userRepository.findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(firstName, lastName);
//        }
    }

    @Override
    public List<User> search(UserSearchFilter userSearchFilter) {
        Specification<User> spec = Specification.where((Specification<User>) null);

        // select * from users where  last_name = ?2

        if (userSearchFilter.getRole() != null) {
            spec = spec.and(UserSpecification.roleEqual(userSearchFilter.getRole()));
        }

        if (userSearchFilter.getDepartmentId() != null) {
            spec = spec.and(UserSpecification.departmentEqual(userSearchFilter.getDepartmentId()));
        }

        if (userSearchFilter.getKeyword() != null) {
            spec = spec.and(UserSpecification.keywordLike(userSearchFilter.getKeyword()));
        }

        return userRepository.findAll(spec);
    }

    //private Integer id;
    //
    //    @Column(name = "username")
    //    private String username;
    //
    //    @Column(name = "password")
    //    private String password;
    //
    //    @Column(name = "first_name")
    //    private String firstName;
    //
    //    @Column(name = "last_name")
    //    private String lastName;
    //
    //    @Column(name = "role")
    //    private String role;
    //
    //    @Column(name = "department_id")
    //    private Integer departmentId;


    // tai_khoan_ngan_hang(username, money)
    // (A, 100.000)
    // (B, 250.000)
    // A thực hiện chuyển cho B 50.000

    // (1) update tai_khonag_ngan_hang set money = 300.000 where username = 'B'
    // (2) update tai_khonag_ngan_hang set money = 50.000 where username = 'A'

    // transaction => sql

    // (1) => thành công
    // => database bị mất điên
    // (2) => không thực hiện

    @Override
    @Transactional
    public User create(CreateUserRequest createUserRequest) {
        // validate
//        if (createUserRequest.getUsername() == null) {
//            throw new BusinessException("username must not be null");
//        }
//        if (createUserRequest.getPassword() == null) {
//            throw new BusinessException("password must not be null");
//        }
        // validate : firstName, lastName, role, departmentId

        // check username already existed
        User existedUser = userRepository.findByUsername(createUserRequest.getUsername());
        if (existedUser != null) {
            throw new BusinessException("username already existed");
        }

        if (createUserRequest.getDepartmentId() != null) {
            Optional<Department> department = departmentRepository.findById(createUserRequest.getDepartmentId());
            if (department.isEmpty()) { // department == null
                throw new BusinessException("Department not found");
            }
        }
        // save user to database
//        User user = new User();
//        user.setUsername(createUserRequest.getUsername());
//        user.setPassword(createUserRequest.getPassword());
//        user.setFirstName(createUserRequest.getFirstName());
//        user.setLastName(createUserRequest.getLastName());
//        user.setRole(createUserRequest.getRole());
//        user.setDepartmentId(createUserRequest.getDepartmentId());

        User user = userMapper.fromCreate(createUserRequest);
        // TODO
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // modelMapper => tự động mapping lúc runtime
        // mapstruct  => tự động mapping lúc compilne time (loombook)

        User createdUser = userRepository.save(user);
        return createdUser;
    }

    @Override
//    @Transactional
    public User update(Integer id, UpdateUserRequest updateUserRequest) {
        // validate phải validate
        // validate department-id có tồn tại hay không
        if (updateUserRequest.getFirstName() == null) {
            throw new RuntimeException("May nhap firsname cho tao");
        }

        // BTVN: api delete, update department

        // ban đầu: fistName : Huan, lastname : Nguyen
        // user => sửa mỗi fistname HUan -> Nguyen
        // => FE : firstName : Nguyen, lastName: Nguyen

        Optional<User> existedOptionalUser = userRepository.findById(id);
        if (existedOptionalUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        User existedUser = existedOptionalUser.get();

        existedUser.setFirstName(updateUserRequest.getFirstName());
        existedUser.setLastName(updateUserRequest.getLastName());
        existedUser.setDepartmentId(updateUserRequest.getDepartmentId());
        existedUser.setPassword(updateUserRequest.getPassword());

        User user = userRepository.save(existedUser);
        // RuntimeException
        return user;

    }

    // security
    // authen (xác thực ) - authentication
    // author (phân quyền) - authorization

    @Override
    @Transactional
    public Boolean delete(Integer id) {
        Optional<User> existedOptionalUser = userRepository.findById(id);
        if (existedOptionalUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
        return true;
    }

    @Override
    public Boolean changePassword(ChangePasswordDto passwordDto) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username);
        if (!passwordEncoder.matches(passwordDto.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("Old password not correct");
        }
        // TODO validate new password as strong format
        user.setPassword(passwordEncoder.encode(passwordDto.getNewPassword()));
        userRepository.save(user);
        return true;
    }
}
