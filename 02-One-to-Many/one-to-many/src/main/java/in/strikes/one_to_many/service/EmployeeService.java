package in.strikes.one_to_many.service;

import in.strikes.one_to_many.entity.Department;
import in.strikes.one_to_many.entity.Employee;
import in.strikes.one_to_many.repository.DepartmentRepository;
import in.strikes.one_to_many.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private DepartmentRepository departmentRepository;
    private EmployeeRepository employeeRepository;

    public EmployeeService(DepartmentRepository departmentRepository,
                           EmployeeRepository employeeRepository){
        this.departmentRepository=departmentRepository;
        this.employeeRepository=employeeRepository;
    }

    //create
    public Employee craeteEmployee(Long id, Employee employee){

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department Not found"));

        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }

    //read all
    public List<Employee> readALlEmployee(){
        return employeeRepository.findAll();
    }

    //read by id
    public Employee raedEmployee(Long id){
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));
    }

    //update
    public Employee updateEmployee(Long id,
                                   Employee employee){
         Employee existing = employeeRepository.findById(id)
                 .orElseThrow(() ->
                         new RuntimeException("Employee not found"));

         existing.setName(employee.getName());

         return employeeRepository.save(existing);
    }

    //delete
    public void deleteEmployee(Long id){

        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        employeeRepository.delete(existing);

    }
}
