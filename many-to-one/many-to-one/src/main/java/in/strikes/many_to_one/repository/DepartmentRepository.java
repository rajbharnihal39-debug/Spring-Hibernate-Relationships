package in.strikes.many_to_one.repository;

import in.strikes.many_to_one.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
