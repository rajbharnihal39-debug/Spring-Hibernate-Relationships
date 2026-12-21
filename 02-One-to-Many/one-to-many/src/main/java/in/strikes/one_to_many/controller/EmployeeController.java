package in.strikes.one_to_many.controller;

import in.strikes.one_to_many.entity.Employee;
import in.strikes.one_to_many.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    //create
    @PostMapping("/department/{departmentId}")
    public Employee createEmployee(@PathVariable Long departmentId,
                                   @RequestBody Employee employee){
        return employeeService.craeteEmployee(departmentId,employee);
    }

    //read all
    @GetMapping
    public List<Employee> readAllEmployee() {
        return employeeService.readALlEmployee();
    }

    //read by id
    @GetMapping("/{id}")
    public Employee readEmployee(@PathVariable Long id){
        return employeeService.raedEmployee(id);
    }

    //update
    @PutMapping("/{id}")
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
