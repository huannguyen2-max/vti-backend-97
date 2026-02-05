package vn.test.vtibackend97_user_management_2.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.test.vtibackend97_user_management_2.common.BaseResponse;
import vn.test.vtibackend97_user_management_2.dto.request.*;
import vn.test.vtibackend97_user_management_2.dto.response.UserResponse;
import vn.test.vtibackend97_user_management_2.entity.User;
import vn.test.vtibackend97_user_management_2.service.UserService;
import vn.test.vtibackend97_user_management_2.service.impl.DepartmentServicePrototype;
import vn.test.vtibackend97_user_management_2.service.impl.DepartmentServiceSingleton;

import java.util.List;

@RestController
@RequiredArgsConstructor // BTVN
//@AllArgsConstructor
//@NoArgsConstructor
public class UserController {

    //    @Autowired
    private final UserService userService;
    private final ApplicationContext applicationContext;


    //    // contructor injection
//    UserController userController = new UserController(tìm UerSerrvice bean đeẻ nhét vào đây);
//
//
//    // field injectionn (@Autowried) => Setter Injection
//    UserController userController = new UserController();
//    userConTroller.setUserSErvivce(tìm UerSerrvice bean đeẻ nhét vào đây);
//
//    //@Autowired => REFLECTION
//    UserController userController = new UserController();
//    // dòng khác

    // spring bean: ~object nhưng dược spring khởi tạo vào quản lý

    // @Component => nói spring biế những bean cần đc khởi tạo  (1)
    // @Autowired => đeẻ nói cho spring biết minnhf đang cần nó inject dependency vào hộ mình  (2)

//    public UserController(UserService userService) {
//        this.userService = userService;
//    }

    // RestFull API

    // các api nên có version
    // lấy ra dữ liệu => http method: GET
    // tạo ra dữ liệu mới => http method: POST
    // cập nhật dữ liệu => http method: PUT
    // xóa dữ liệu => http method: DELETE

    // http status code

    // thành công: 200/201 (2xx)
    // lỗi do người dùng : 4xx (400 - bad request, 404 not found)
    // lỗi từ hệ thống (code ngu ) => 5xx

    // RESTFULL -> tiêu chuẩn thiết kế api

    // page: (thứ tự của page ) : trang 1, trang 2, trang 3, trang 4 => page bắt đầu từ 0
    // size: kích thưcơcs của moỗi trang (số bản ghi tối đa trên trang đó)

    // http://localhost:8987/v1/users
    @GetMapping("/v1/users")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<BaseResponse<List<UserResponse>>> getAllUsers(Pageable pageable) {

        // Con chó con là con của Con chó
        // Con chó là con của Động vật 4 chân
        // Động vật 4 chân là con của Động vật

        var bean1 = applicationContext.getBean(DepartmentServiceSingleton.class);
        var bean2 = applicationContext.getBean(DepartmentServiceSingleton.class);
        var bean3 = applicationContext.getBean(DepartmentServicePrototype.class);
        var bean4 = applicationContext.getBean(DepartmentServicePrototype.class);

        var service2 = applicationContext.getBean(UserService.class);
        System.out.println(service2 == userService);
        System.out.println(bean1 == bean2);
        System.out.println(bean3 == bean4);
//
//        UserController userController = new UserController();
//        userController.setUserSErvice(bean-Userservice);
//
//
//        UserController userController1 = new UserController(bean-UserService);
        var data = userService.getAllUserFromService(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(BaseResponse.ofSuccess(data));
    }

    // http://localhost:8080/v1/user/5

    @GetMapping("/v1/users/{id}")
    public User getUserById(@PathVariable Integer id) {
        return userService.findUserById(id);
    }

    @GetMapping("/v1/users/first-name")
    public List<User> findByFirstName(@RequestParam String firstName) {
        return userService.findUsersByFirstName(firstName);
    }

    // 1. tìm kiếm user theo lastName
    // 2. TÌM KIẾM user theo lastName và fistName :
    // + nhập fistname, nhưng k nhập lastName  (nhập 1 trong 2 )
    // + nhập cả 2,

    @GetMapping("/v1/users/first-name-and-last-name")
    public List<User> findByName(UserFilter userFilter) {
        return userService.search(userFilter.getFirstName(), userFilter.getLastName());
    }

    @GetMapping("/v1/users/search")
    public List<User> findByName(UserSearchFilter userSearchFilter) {
        return userService.search(userSearchFilter);
    }

    // 1. code API search theo nhiều tiêu chí của User:
    // + ids: danh sách id (không phải là 1 id)
    // + username
    // + fistName
    // + lastName
    // + role
    // + departmentIds: danh sách phòng ban (không phải là 1 phòng ban)

    // 2. code API search tương tự với departments, riêng date search theo 1 khoảng thời gian (ví dụ
    // tìm các phòng ban tạo từ ngày 1/1/2026 đến 12/1/2026)
    // + ids:
    // + name:
    // + createdDateFrom : Instant/Date (gợi ý sử dụng @JsonFormat để format date phù hợp )
    // + createdDateTo:  Instant/Date

    // lấy dữ liêu => GET
    // tạo ra 1 dữ liệu mới => POST

    // singleton
    // prototype
    // request, sesstion => ít udùng (bỏ qua) vì nó chỉ apply cho spring web

    // postman: màu cam, hình ng ở giữa
    @PostMapping("/v1/users")
    public User create(@Valid @RequestBody CreateUserRequest user) {
        return userService.create(user);
    }

    @PutMapping("/v1/users/{id}")
    public User update(
            @PathVariable Integer id,
            @RequestBody UpdateUserRequest updateUserRequest) {
        return userService.update(id, updateUserRequest);
    }

    @DeleteMapping("/v1/users/{id}")
    public Boolean delete(@PathVariable Integer id) {
        return userService.delete(id);
    }

    @PostMapping("/v1/change-password")
    public ResponseEntity<BaseResponse<Boolean>> changePassword(@RequestBody @Valid ChangePasswordDto changePasswordDto) {
        return ResponseEntity.ok(new BaseResponse<>(userService.changePassword(changePasswordDto), "Change password success"));
    }

    // TẠO MỚI => create
    // lấy thông tin => read
    // cập nhật thông tin user => UPDATE
    // xóa user => delete
    // CRUD
    // GIT

    // phân quyền =>
    // public api tạo tài khoản (đăng ký tài khoản)
    // đổi mật khẩu
    // ghép api load danh sách user
    // ghép api tạo phòng ban
    // ghép api cập nhật phòng ban


    // swagger
}
