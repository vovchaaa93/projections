package com.example.service;

import com.example.entity.Employee;
import com.example.projection.EmployeeProjection;
import com.example.repository.EmployeeRepository;
import com.example.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository,  DepartmentRepository departmentRepository ) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public Employee findById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Работник не найден"));
    }

    public Employee create(Employee employee) {
        if (employee.getDepartment() != null && employee.getDepartment().getId() != null) {
            if (!departmentRepository.existsById(employee.getDepartment().getId())) {
                throw new RuntimeException("Не найден отдел");
            }
        }
        return employeeRepository.save(employee);
    }

    public Employee update(Long id, Employee employeeDetails) {
        Employee newEmployee = employeeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Не найден работник"));
        newEmployee.setFirstName(employeeDetails.getFirstName());
        newEmployee.setLastName(employeeDetails.getLastName());
        newEmployee.setPosition(employeeDetails.getPosition());
        newEmployee.setSalary(employeeDetails.getSalary());
        newEmployee.setDepartment(employeeDetails.getDepartment());
        return employeeRepository.save(newEmployee);
    }

    public void deleteById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Не найден работник"));
        employeeRepository.delete(employee);
    }

    public List<EmployeeProjection> findAllWithProjection() {
        return employeeRepository.findAllWithProjection();
    }

    public List<EmployeeProjection> findByDepartmentIdWithProjection(Long departmentId) {
        return employeeRepository.findByDepartmentIdWithProjection(departmentId);
    }

    public EmployeeProjection findByIdWithProjection(Long id) {
        return employeeRepository.findByIdWithProjection(id)
                .orElseThrow(()-> new RuntimeException("Не найден работник"));
    }
}