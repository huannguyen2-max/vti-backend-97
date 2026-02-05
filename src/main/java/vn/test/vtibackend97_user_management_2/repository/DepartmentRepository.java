package vn.test.vtibackend97_user_management_2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.test.vtibackend97_user_management_2.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}
