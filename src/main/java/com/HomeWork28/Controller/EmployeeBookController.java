package com.HomeWork28.Controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HomeWork28.Service.EmployeeService;
import com.HomeWork28.model.Employee;

@RestController
@RequestMapping("/departments")
public class EmployeeBookController {

    @Autowired
    EmployeeService employeeService;

    @GetMapping(value = "/all", params = "departmentId")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@RequestParam int departmentId) {
        return ResponseEntity.ok(employeeService.getEmployeesDepartment(departmentId));
    }

    @GetMapping("/all")
    public ResponseEntity<Map<Integer, List<Employee>>> getAllEmployeeGroupedByDepartament() {
        return ResponseEntity.ok(employeeService.getAllEmployeeGroupedByDepartament());
    }

    @GetMapping("/max-salary")
    public ResponseEntity<Optional<Employee>> getMaxSalaryEmployeeByDepartment(@RequestParam int departmentId) {
        return ResponseEntity.ok(employeeService.getMaxSalaryEmployeeByDepartment(departmentId));
    }

    @GetMapping("/min-salary")
    public ResponseEntity<Optional<Employee>> getMinSalaryEmployeeByDepartament(@RequestParam int departmentId) {
        return ResponseEntity.ok(employeeService.getMinSalaryEmployeeByDepartment(departmentId));
    }


}
