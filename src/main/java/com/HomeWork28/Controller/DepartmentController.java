package com.HomeWork28.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.HomeWork28.model.Employee;
import com.HomeWork28.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/{id}/employees")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable int id) {
        return ResponseEntity.ok(departmentService.getEmployeesByDepartment(id));
    }

    @GetMapping("/{id}/salary/sum")
    public ResponseEntity<Double> getSumSalaryByDepartment(@PathVariable int id) {
        return ResponseEntity.ok(departmentService.getSumSalaryByDepartment(id));
    }

    @GetMapping("/{id}/salary/max")
    public ResponseEntity<Optional<Employee>> getMaxSalaryByDepartment(@PathVariable int id) {
        return ResponseEntity.ok(departmentService.getMaxSalaryByDepartment(id));
    }

    @GetMapping("/{id}/salary/min")
    public ResponseEntity<Optional<Employee>> getMinSalaryByDepartment(@PathVariable int id) {
        return ResponseEntity.ok(departmentService.getMinSalaryByDepartment(id));
    }

    @GetMapping("/employees")
    public ResponseEntity<Map<Integer, List<Employee>>> getAllEmployeesGroupedByDepartment() {
        return ResponseEntity.ok(departmentService.getAllEmployeesGroupedByDepartment());
    }
}
