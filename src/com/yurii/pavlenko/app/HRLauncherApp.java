package com.yurii.pavlenko.app;

import com.yurii.pavlenko.employee.Employee;
import com.yurii.pavlenko.employee.developer.Developer;

/**
 * Entry point for demonstrating polymorphic behavior in the HR system.
 */
public class HRLauncherApp {

    public static void main(String[] args) {
        // Declare a variable of the base type (Employee)
        Employee employee;

        // Upcasting: Assigning a specialized Developer object to the general reference
        employee = new Developer();

        // The JVM uses dynamic binding to call the Developer's version of work()
        employee.work();
    }
}