### You're developing an HR system for a large corporation, where each employee has a unique role, but they all simply "work."

#### - Create a base class, Employee, with a void work() method that will display a common phrase: "The employee is working." This will be the standard for everyone in your company.

#### - Now add a key player to the company—the developer. Create a class, Developer, that inherits from Employee. A developer, of course, doesn't just "work"; they write code! So, override the work() method in the Developer class so that it accurately describes their activity: "The developer writes code."

#### - In the main method, imagine that you've been tasked with evaluating the performance of one of your employees, but you only know them as a "generic" employee. Declare a variable of type Employee. Then, as if by magic, assign a Developer object to this variable. Now call the work() method on this variable. Your program should clearly show what this employee does by displaying: "The developer writes code." This clearly demonstrates how a system oriented toward a generic role still correctly invokes specific behavior.

```java
public class Solution {
    public static void main(String[] args) {
        // Declare a variable of the base type
        Employee employee;
        
        // Assign it an object of the Developer subclass
        employee = new Developer();
        
        // Polymorphic call: the overridden version from Developer will be executed
        employee.work(); // Expected output: "The developer is writing code."
    }
}
```
