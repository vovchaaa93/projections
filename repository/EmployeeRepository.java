package com.example.repository;

import com.example.entity.Employee;
import com.example.projection.EmployeeProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT CONCAT(e.firstName, ' ', e.lastName) as fullName, " +
            "e.position as position, " +
            "d.name as departmentName " +
            "FROM Employee e LEFT JOIN e.department d")
    List<EmployeeProjection> findAllWithProjection();

    @Query("SELECT CONCAT(e.firstName, ' ', e.lastName) as fullName, " +
            "e.position as position, " +
            "d.name as departmentName " +
            "FROM Employee e LEFT JOIN e.department d WHERE e.department.id = :departmentId")
    List<EmployeeProjection> findByDepartmentIdWithProjection(Long departmentId);

    @Query("SELECT CONCAT(e.firstName, ' ', e.lastName) as fullName, " +
            "e.position as position, " +
            "d.name as departmentName " +
            "FROM Employee e LEFT JOIN e.department d WHERE e.id = :id")
    Optional<EmployeeProjection> findByIdWithProjection(Long id);
}