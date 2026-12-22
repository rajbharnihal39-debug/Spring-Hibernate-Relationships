package in.strikes.many_to_one.service;

import in.strikes.many_to_one.entity.Department;
import in.strikes.many_to_one.entity.Employee;
import in.strikes.many_to_one.repository.DepartmentRepository;
import in.strikes.many_to_one.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;
    private DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository,
                           DepartmentRepository departmentRepository){
        this.employeeRepository=employeeRepository;
        this.departmentRepository=departmentRepository;
    }

    public Employee createEmployee(Long id, Employee employee){

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        employee.setDepartment(department);

        return employeeRepository.save(employee);

    }

    public List<Employee> getAll(){
        return employeeRepository.findAll();
    }

    public Employee getById(Long id){
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));
    }

    public Employee updateEmployee(Long id, Employee employee){

        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        existing.setName(employee.getName());

        return employeeRepository.save(existing);
    }

    public void deleteEmployee(Long id){
         employeeRepository.findById(id);
    }
}
