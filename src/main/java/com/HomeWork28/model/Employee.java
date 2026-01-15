package com.HomeWork28.model;

import lombok.Data;

@Data
public class Employee {
    private String fullName;
    private int departmentNumber;
    private double salary;
    private static int count;
    private int id;

    public Employee(String fullName, int departmentNumber, double salary) {
        id = incrementId();
        this.fullName = fullName;
        this.departmentNumber = departmentNumber;
        this.salary = salary;

    }

    public static int incrementId() {
        count++;
        return count;
    }

    @Override
    public String toString() {
        return String.format("Сотрудник %s: %s, отдел: %s, заработная плата: %s руб.", id, fullName, departmentNumber,
                salary);
    }

}