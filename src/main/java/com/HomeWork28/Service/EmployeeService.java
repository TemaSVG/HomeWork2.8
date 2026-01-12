package com.HomeWork28.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.HomeWork28.model.Employee;

import jakarta.annotation.PostConstruct;

@Service
public class EmployeeService {

    private List<Employee> collection = new ArrayList<>();

    @PostConstruct
    public void init() {
        collection.add(new Employee("Иван Иванов", 1, 50000));
        collection.add(new Employee("Петр Петров", 1, 60000));
        collection.add(new Employee("Мария Сидорова", 2, 55000));
    }

    public Map<Integer, List<Employee>> getAllEmployeeGroupedByDepartament() {
        return collection.stream()
                .collect(Collectors.groupingBy(Employee::getDepartmentNumber));
    }

    public List<Employee> getEmployeesDepartment(int departmentNumber) {
        return collection.stream()
                .filter(employee -> employee.getDepartmentNumber() == departmentNumber)
                .collect(Collectors.toList());
    }

    public Optional<Employee> getMinSalaryEmployeeByDepartment(int departmentNumber) {
        return getEmployeesDepartment(departmentNumber).stream()
                .min(Comparator.comparingDouble(Employee::getSalary));
    }

    public Optional<Employee> getMaxSalaryEmployeeByDepartment(int departmentNumber) {
        return getEmployeesDepartment(departmentNumber).stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
    }
}
