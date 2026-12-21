package in.strikes.one_to_many.service;

import in.strikes.one_to_many.entity.Department;
import in.strikes.one_to_many.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DepartmentService {

    private  DepartmentRepository departmentRepository;

    public DepartmentService(
            DepartmentRepository departmentRepository) {

        this.departmentRepository = departmentRepository;
    }

    //create
    public Department saveDepartment(Department department){
        return departmentRepository.save(department);
    }

    //read all
    public List<Department> readAllDepartment(){
        return departmentRepository.findAll();
    }

    //read by id
    public Department readDepartment(Long id){
        return departmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));
    }

    //update
    public Department updateDepartment(Long id, Department department){

        Department existing = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        existing.setName(department.getName());

        return departmentRepository.save(existing);

    }

    //delete
    public Department deleteDepartment(Long id){

        Department existing = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        departmentRepository.deleteById(id);

        return existing;

    }
}
