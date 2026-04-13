package com.yurii.pavlenko.employee.developer;

import com.yurii.pavlenko.employee.Employee;

/**
 * Specialized class representing a software developer.
 */
public class Developer extends Employee {

    /**
     * Overrides the work method to specify coding as the developer's activity.
     */
    @Override
    public void work() {
        System.out.println("The developer writes code.");
    }
}