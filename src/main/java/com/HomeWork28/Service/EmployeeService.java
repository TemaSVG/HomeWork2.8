package com.HomeWork28.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.HomeWork28.model.Employee;


@Service
public class EmployeeService {

    private List<Employee> collection = new ArrayList<>();

    public void addEmployee(Employee employee) {
        collection.add(employee);
    }

    public void removeEmployee(int id) {
        collection.removeIf(employee -> employee.getId() == id);
    }

    public Optional<Employee> findEmployee(int id) {
        return collection.stream()
                .filter(employee -> employee.getId() == id)
                .findFirst();
    }

    public List<Employee> getAllEmployees() {
        return collection;
    }
}
