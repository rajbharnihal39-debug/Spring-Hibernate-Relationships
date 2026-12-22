package in.strikes.many_to_one.service;

import in.strikes.many_to_one.entity.Department;
import in.strikes.many_to_one.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository){
        this.departmentRepository=departmentRepository;
    }

    public Department createDepartment(Department department){
        return departmentRepository.save(department);
    }

    public List<Department> getAll(){
        return departmentRepository.findAll();
    }

    public Department getById(Long id){
        return departmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));
    }

    public Department updateDepartment(Long id,Department department){

        Department existing = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not Found"));

        existing.setName(department.getName());

        return departmentRepository.save(existing);
    }

    public void deleteDepartment(Long id){
        departmentRepository.deleteById(id);
    }
}
