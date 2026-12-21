package in.strikes.one_to_many.repository;

import in.strikes.one_to_many.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    List<Employee> findByDepartmentId(Long departmentId);


}
