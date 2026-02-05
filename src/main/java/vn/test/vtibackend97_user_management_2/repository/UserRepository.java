package vn.test.vtibackend97_user_management_2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import vn.test.vtibackend97_user_management_2.entity.User;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {

    // viết câu query theo cú pháp của JPA
    // viết câu query theo cú pháp của Mysql  (Oracle, Mariadb, Sql Server)

    // method  => ưu tiên
    // viết thêo cú pháp của JPA
    // viết theo cú pháp của Mysql
//    @Query(value = "select u from User u where u.username = :username")
//    @Query(value = "select * from users where username =:username", nativeQuery = true)
    User findByUsername(String username);

    // select * from users where username = '???'

    List<User> findByFirstNameContainingIgnoreCase(String firstName);

    // select * from users where upper(first_name) like '%username%'

    List<User> findByLastNameContainingIgnoreCase(String lastName);

    List<User> findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(String firstName, String lastName);

    List<User> findByIdIn(List<Integer> ids);
    // select * from users where id in (1, 5, 10,15);

    List<User> findByIdInOrderByFirstNameDesc(List<Integer> ids);

//    @Override
//    Page<User> findAll(Pageable pageable);

    // select * from users where id in (1, 3, 6,10, 15) order by first_name desc;
}
