package com.HomeWork28.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.HomeWork28.model.Employee;

class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeService();
    }

    @Test
    void testAddEmployee() {
        Employee employee = new Employee("Иван Иванов", 1, 50000);
        employeeService.addEmployee(employee);
        
        List<Employee> allEmployees = employeeService.getAllEmployees();
        assertEquals(1, allEmployees.size());
        assertTrue(allEmployees.contains(employee));
    }

    @Test
    void testAddMultipleEmployees() {
        Employee employee1 = new Employee("Иван Иванов", 1, 50000);
        Employee employee2 = new Employee("Петр Петров", 2, 60000);
        
        employeeService.addEmployee(employee1);
        employeeService.addEmployee(employee2);
        
        List<Employee> allEmployees = employeeService.getAllEmployees();
        assertEquals(2, allEmployees.size());
    }

    @Test
    void testAddDuplicateEmployee() {
        Employee employee = new Employee("Иван Иванов", 1, 50000);
        employeeService.addEmployee(employee);
        employeeService.addEmployee(employee); // добавляем того же сотрудника
        
        List<Employee> allEmployees = employeeService.getAllEmployees();
        assertEquals(2, allEmployees.size()); // оба добавлены
    }

    @Test
    void testRemoveExistingEmployee() {
        Employee employee = new Employee("Иван Иванов", 1, 50000);
        employeeService.addEmployee(employee);
        
        employeeService.removeEmployee(employee.getId());
        
        List<Employee> allEmployees = employeeService.getAllEmployees();
        assertEquals(0, allEmployees.size());
    }

    @Test
    void testRemoveNonExistingEmployee() {
        Employee employee = new Employee("Иван Иванов", 1, 50000);
        employeeService.addEmployee(employee);
        
        employeeService.removeEmployee(999); // несуществующий ID
        
        List<Employee> allEmployees = employeeService.getAllEmployees();
        assertEquals(1, allEmployees.size()); // сотрудник остался
    }

    @Test
    void testFindExistingEmployee() {
        Employee employee = new Employee("Иван Иванов", 1, 50000);
        employeeService.addEmployee(employee);
        
        Optional<Employee> found = employeeService.findEmployee(employee.getId());
        
        assertTrue(found.isPresent());
        assertEquals(employee.getId(), found.get().getId());
        assertEquals("Иван Иванов", found.get().getFullName());
    }

    @Test
    void testFindNonExistingEmployee() {
        Optional<Employee> found = employeeService.findEmployee(999);
        
        assertFalse(found.isPresent());
    }

    @Test
    void testGetAllEmployeesWhenEmpty() {
        List<Employee> allEmployees = employeeService.getAllEmployees();
        
        assertTrue(allEmployees.isEmpty());
    }

    @Test
    void testGetAllEmployees() {
        Employee employee1 = new Employee("Иван Иванов", 1, 50000);
        Employee employee2 = new Employee("Петр Петров", 2, 60000);
        
        employeeService.addEmployee(employee1);
        employeeService.addEmployee(employee2);
        
        List<Employee> allEmployees = employeeService.getAllEmployees();
        assertEquals(2, allEmployees.size());
        assertTrue(allEmployees.contains(employee1));
        assertTrue(allEmployees.contains(employee2));
    }
}
