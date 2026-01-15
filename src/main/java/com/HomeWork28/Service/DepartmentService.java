package com.HomeWork28.service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HomeWork28.model.Employee;

@Service
public class DepartmentService {

    @Autowired
    private EmployeeService employeeService;

    public List<Employee> getEmployeesByDepartment(int departmentNumber) {
        return employeeService.getAllEmployees().stream()
                .filter(employee -> employee.getDepartmentNumber() == departmentNumber)
                .collect(Collectors.toList());
    }

    public Optional<Employee> getMinSalaryByDepartment(int departmentNumber) {
        return getEmployeesByDepartment(departmentNumber).stream()
                .min(Comparator.comparingDouble(Employee::getSalary));
    }

    public Optional<Employee> getMaxSalaryByDepartment(int departmentNumber) {
        return getEmployeesByDepartment(departmentNumber).stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
    }

    public Map<Integer, List<Employee>> getAllEmployeesGroupedByDepartment() {
        return employeeService.getAllEmployees().stream()
                .collect(Collectors.groupingBy(Employee::getDepartmentNumber));
    }

    public double getSumSalaryByDepartment(int departmentNumber) {
        return getEmployeesByDepartment(departmentNumber).stream()
                .mapToDouble(Employee::getSalary)
                .sum();
    }
}
