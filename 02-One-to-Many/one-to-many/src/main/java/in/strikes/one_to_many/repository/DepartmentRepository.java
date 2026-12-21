package in.strikes.one_to_many.repository;

import in.strikes.one_to_many.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Long> {


}
