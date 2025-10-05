package com.example.controller;

import com.example.entity.Employee;
import com.example.projection.EmployeeProjection;
import com.example.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.findAll();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.findById(id);
        return ResponseEntity.ok(employee);
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee newEmployee = employeeService.create(employee);
        return ResponseEntity.ok(newEmployee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id,
                                                   @RequestBody Employee employeeDetails) {
        Employee employee = employeeService.update(id, employeeDetails);
        return ResponseEntity.ok(employee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/projection")
    public ResponseEntity<List<EmployeeProjection>> getAllEmployeesWithProjection() {
        List<EmployeeProjection> employeeProjections = employeeService.findAllWithProjection();
        return ResponseEntity.ok(employeeProjections);
    }

    @GetMapping("/projection/{id}")
    public ResponseEntity<EmployeeProjection> getEmployeeProjectionById(@PathVariable Long id) {
        EmployeeProjection employeeProjection = employeeService.findByIdWithProjection(id);
        return ResponseEntity.ok(employeeProjection);
    }

    @GetMapping("/department/{departmentId}/projection")
    public ResponseEntity<List<EmployeeProjection>> getEmployeesByDepartmentWithProjection(
            @PathVariable Long departmentId) {
        List<EmployeeProjection> employeeProjections = employeeService.findByDepartmentIdWithProjection(departmentId);
        return ResponseEntity.ok(employeeProjections);
    }

}