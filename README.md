# HR System: Polymorphic Employee Roles (JavaBasics_Task_306_V0.1)

## 📖 Description
In large enterprise systems, it is essential to manage various entities through a unified interface. This project demonstrates **Polymorphism** using an HR management scenario. By defining a generic `Employee` class and a specialized `Developer` subclass, we show how Java's runtime environment correctly identifies and executes specialized behavior. Even when a developer is treated as a generic employee in the code, their specific "work" (writing code) is correctly invoked, ensuring that the system remains both flexible and accurate.

## 📋 Requirements Compliance
- **Base Abstraction**: Established the `Employee` class as the foundation for all corporate roles.
- **Role Specialization**: Implemented the `Developer` class with an overridden `work()` method.
- **Polymorphic Reference**: Demonstrated assigning a subclass instance to a superclass reference variable.
- **Runtime Method Resolution**: Confirmed that the "Developer writes code" output is produced via the superclass reference.
- **Clean Architecture**: Followed a modular package structure separating domain roles from the application launcher.

## 🚀 Architectural Stack
- Java 8+ (Inheritance, Polymorphism, Method Overriding)

## 🏗️ Implementation Details
- **Employee**: The base class providing a default definition of labor.
- **Developer**: A specialized role that refines the working process.
- **HRLauncherApp**: The execution entry point simulating employee performance evaluation.

## 📋 Expected result
```text
The developer writes code.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_306/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── HRLauncherApp.java
    │                 └── employee/
    │                     ├── developer/
    │                     │   └── Developer.java
    │                     └── Employee.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.employee.Employee;
import com.yurii.pavlenko.employee.developer.Developer;

public class HRLauncherApp {
    public static void main(String[] args) {
        Employee employee;
        employee = new Developer();
        employee.work();
    }
}
```
```java
package com.yurii.pavlenko.employee;

public class Employee {
    public void work() {
        System.out.println("The employee is working.");
    }
}
```
```java
package com.yurii.pavlenko.employee.developer;

import com.yurii.pavlenko.employee.Employee;

public class Developer extends Employee {

    @Override
    public void work() {
        System.out.println("The developer writes code.");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
