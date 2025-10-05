package com.example.service;

import com.example.entity.Department;
import com.example.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    public Department findById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Не найден отдел"));
    }

    public Department findByName(String name) {
        return departmentRepository.findByName(name)
                .orElseThrow(()-> new RuntimeException("Не найден отдел"));
    }

    public Department create(Department department) {
        if (departmentRepository.existsByName(department.getName())) {
            throw new RuntimeException("Отдел уже существует");
        }
        Department newDep = new Department();
        newDep.setName(department.getName());
        return departmentRepository.save(newDep);
    }

    public Department update(Long id, Department department) {
        Department updateDep = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Не найден отдел"));
        updateDep.setName(department.getName());
        return departmentRepository.save(updateDep);
    }

    public void delete(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Не найден отдел"));
        departmentRepository.delete(department);
    }
}