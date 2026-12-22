package in.strikes.many_to_one.repository;

import in.strikes.many_to_one.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
