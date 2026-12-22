package in.strikes.many_to_one.controller;

import in.strikes.many_to_one.entity.Employee;
import in.strikes.many_to_one.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //create
    @PostMapping("{deptid}")
    public Employee createEmployee(@PathVariable ("deptid")Long id,
                                   @RequestBody Employee employee){
        return employeeService.createEmployee(id,employee);
    }

    //get all
    @GetMapping
    public List<Employee> getAllEmployee(){
        return employeeService.getAll();
    }

    //get id
    @GetMapping("{id}")
    public Employee getById(@PathVariable Long id){
        return employeeService.getById(id);
    }

    //update
    @PutMapping("{id}")
    public Employee updateEmployee(@PathVariable Long id,
                                   @RequestBody Employee employee){
        return employeeService.updateEmployee(id,employee);
    }

    //delete
    @DeleteMapping("{id}")
    public String deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);

        return "Employee Deleted Successfully";
    }
}