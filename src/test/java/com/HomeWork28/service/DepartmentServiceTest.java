package com.HomeWork28.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.HomeWork28.model.Employee;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private DepartmentService departmentService;

    private List<Employee> testEmployees;

    @BeforeEach
    void setUp() {
        testEmployees = new ArrayList<>();
        testEmployees.add(new Employee("Иван Иванов", 1, 50000));
        testEmployees.add(new Employee("Петр Петров", 1, 60000));
        testEmployees.add(new Employee("Мария Сидорова", 2, 55000));
    }

    @Test
    void testGetEmployeesByDepartment_ExistingDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(testEmployees);

        List<Employee> result = departmentService.getEmployeesByDepartment(1);

        assertEquals(2, result.size());
        assertEquals(1, result.get(0).getDepartmentNumber());
        assertEquals(1, result.get(1).getDepartmentNumber());
    }

    @Test
    void testGetEmployeesByDepartment_NonExistingDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(testEmployees);

        List<Employee> result = departmentService.getEmployeesByDepartment(999);

        assertTrue(result.isEmpty());
    }

    @Test
    void testGetEmployeesByDepartment_EmptyList() {
        when(employeeService.getAllEmployees()).thenReturn(new ArrayList<>());

        List<Employee> result = departmentService.getEmployeesByDepartment(1);

        assertTrue(result.isEmpty());
    }

    @Test
    void testGetSumSalaryByDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(testEmployees);

        double result = departmentService.getSumSalaryByDepartment(1);

        assertEquals(110000.0, result, 0.01);
    }

    @Test
    void testGetSumSalaryByDepartment_EmptyDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(testEmployees);

        double result = departmentService.getSumSalaryByDepartment(999);

        assertEquals(0.0, result, 0.01);
    }

    @Test
    void testGetMaxSalaryByDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(testEmployees);

        Optional<Employee> result = departmentService.getMaxSalaryByDepartment(1);

        assertTrue(result.isPresent());
        assertEquals(60000, result.get().getSalary(), 0.01);
        assertEquals("Петр Петров", result.get().getFullName());
    }

    @Test
    void testGetMaxSalaryByDepartment_NonExistingDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(testEmployees);

        Optional<Employee> result = departmentService.getMaxSalaryByDepartment(999);

        assertFalse(result.isPresent());
    }

    @Test
    void testGetMinSalaryByDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(testEmployees);

        Optional<Employee> result = departmentService.getMinSalaryByDepartment(1);

        assertTrue(result.isPresent());
        assertEquals(50000, result.get().getSalary(), 0.01);
        assertEquals("Иван Иванов", result.get().getFullName());
    }

    @Test
    void testGetMinSalaryByDepartment_NonExistingDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(testEmployees);

        Optional<Employee> result = departmentService.getMinSalaryByDepartment(999);

        assertFalse(result.isPresent());
    }

    @Test
    void testGetAllEmployeesGroupedByDepartment() {
        when(employeeService.getAllEmployees()).thenReturn(testEmployees);

        Map<Integer, List<Employee>> result = departmentService.getAllEmployeesGroupedByDepartment();

        assertEquals(2, result.size());
        assertEquals(2, result.get(1).size());
        assertEquals(1, result.get(2).size());
    }

    @Test
    void testGetAllEmployeesGroupedByDepartment_EmptyList() {
        when(employeeService.getAllEmployees()).thenReturn(new ArrayList<>());

        Map<Integer, List<Employee>> result = departmentService.getAllEmployeesGroupedByDepartment();

        assertTrue(result.isEmpty());
    }
}
