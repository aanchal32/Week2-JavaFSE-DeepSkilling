package com.example.springdatajpademo.repository;

import com.example.springdatajpademo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    List<Employee> findByDepartment(String department);

    List<Employee> findBySalaryGreaterThan(Double salary);

    Optional<Employee> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("SELECT e FROM Employee e WHERE LOWER(e.department) = LOWER(:department)")
    List<Employee> findByDepartmentIgnoreCase(@Param("department") String department);

    @Query("SELECT e FROM Employee e WHERE e.salary BETWEEN :minSalary AND :maxSalary ORDER BY e.salary ASC")
    List<Employee> findBySalaryBetween(@Param("minSalary") Double minSalary,
                                       @Param("maxSalary") Double maxSalary);

    @Query(value = "SELECT * FROM employees WHERE name LIKE %:name%", nativeQuery = true)
    List<Employee> searchByName(@Param("name") String name);
}
