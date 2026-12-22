package in.strikes.many_to_one.controller;

import in.strikes.many_to_one.entity.Department;
import in.strikes.many_to_one.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    private DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService){
        this.departmentService=departmentService;
    }

    //create
    @PostMapping
    public Department createDepartment(@RequestBody Department department){
        return departmentService.createDepartment(department);
    }

    //get All
    @GetMapping
    public List<Department> getALLDepartment(){
        return departmentService.getAll();
    }

    //get by id
    @GetMapping("{id}")
    public Department department(@PathVariable Long id){
        return departmentService.getById(id);
    }

    //update
    @PutMapping("{id}")
    public Department deleteDepartment(@PathVariable Long id,
                                       @RequestBody Department department){
        return departmentService.updateDepartment(id,department);
    }

    //delete
    @DeleteMapping("{id}")
    public String deleteDepartment(@PathVariable Long id){
        departmentService.deleteDepartment(id);

        return "Department deleted Sucessfully";
    }
}
