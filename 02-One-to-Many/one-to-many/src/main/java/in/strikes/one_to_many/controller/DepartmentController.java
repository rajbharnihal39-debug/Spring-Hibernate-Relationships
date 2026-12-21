package in.strikes.one_to_many.controller;

import in.strikes.one_to_many.entity.Department;
import in.strikes.one_to_many.service.DepartmentService;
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
    public Department craeteDepartment(@RequestBody Department department){
        return departmentService.saveDepartment(department);
    }

    //read all
    @GetMapping
    public List<Department> readAllDepartment(){
        return departmentService.readAllDepartment();
    }

    //read by id
    @GetMapping("{id}")
    public Department readDepartment(@PathVariable Long id){
        return departmentService.readDepartment(id);
    }

    //update
    @PutMapping("{id}")
    public Department updateDepartment(@PathVariable Long id,
                                       @RequestBody Department department){
        return departmentService.updateDepartment(id,department);
    }

    //delete
    @DeleteMapping("/{id}")
    public String deleteDepartment(@PathVariable Long id){

        departmentService.deleteDepartment(id);

        return"Student deleted successfully";
    }



}
