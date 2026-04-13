## The concept of polymorphism and why it is needed

### 1. Introduction

**Polymorphism** is one of the three fundamental concepts of object-oriented programming (along with inheritance and encapsulation). Literally, the word comes from the Greek "poly" (many) and "morph" (form). In programming, this means: **one interface - many implementations**.

**Definition**

**Polymorphism** is the ability of objects of different classes to respond differently to the same messages (method calls).

That is, if you have a **makeSound()** method, you can call it on any animal, but a cat will meow, a dog will bark, and a cow will moo. To a programmer, it's simply a call to **animal.makeSound()**, but what actually happens depends on the specific object behind that variable.

**Real-Life Analogy**

Imagine you have a TV remote control at home, and the same remote can control speakers, a projector, and even a coffee machine. You press the "turn on" button — **turnOn()** — and each device reacts differently. The key is that they all have a "power button," but the implementation is different.

#### Java Example

```java
class Animal {
    void makeSound(){
    System.out.println("Some sound...");
    }
}

class Dog extends Animal {
    @Override
    void makeSound(){
    System.out.println("Woof!");
    }
}

class Cat extends Animal {
    @Override
    void makeSound(){
    System.out.println("Meow!");
    }
}

class Cow extends Animal {
    @Override
    void makeSound(){
    System.out.println("Moo!");
    }
}
```
Now we can do this:
```java
Animal animal1 = new Dog();
Animal animal2 = new Cat();
Animal animal3 = new Cow();

animal1.makeSound(); // Woof!
animal2.makeSound(); // Meow!
animal3.makeSound(); // Moo!
```

Note: all variables are of type **Animal**, but the result of the call depends on the actual object type.

### 2. Types of Polymorphism

In Java (and most OOP languages), there are two main types of polymorphism:

#### Compiler (static) polymorphism — method overloading

This is when a single class has multiple methods with the same name but different parameters. The compiler decides which method to call based on the passed arguments.

Example (let's look ahead — more details in the next lecture):

```java
class Printer {
    void print(int x) {
    System.out.println("Number: " + x);
    }
    
    void print(String s) {
    System.out.println("String: " + s);
    }
}
```

#### Dynamic Polymorphism - Method Overriding

This is when a method is defined in the base class and then overridden in subclasses. Which method is called is decided at runtime, depending on the actual type of the object.

Example: see above with animals.

### 3. Why Polymorphism?

Polymorphism isn't just a fancy interview phrase. It's a tool that makes your code flexible, extensible, and maintainable.

Code Versatility

You can write code that works with objects of a base type without worrying about the details of their implementation. For example, if you have a list of animals, you can iterate through it and call makeSound() on each one without worrying about whether it's a cat or a dog.

```java
Animal[] animals = { new Dog(), new Cat(), new Cow() };

    for (Animal animal : animals) {
    animal.makeSound(); // The "correct" method will be called every time
    }
```

**Ease of Extension**

If tomorrow your boss comes to you and says, "Let's add a parrot!", you simply write a new class **Parrot extends Animal** and add it to the array. All the rest of the code remains the same. This is **open for extension and closed for modification** (the **OCP** principle from SOLID).

**Architectural Simplification**

You can build complex systems where individual parts interact with each other through abstractions (base classes or interfaces) without worrying about concrete implementations. This saves time, stress, and coffee.

### 4. Key Concepts: Reference and Actual Types

**Reference Type of a Variable**

When you write **Animal animal = new Dog();**, the **animal** variable has a reference type of **Animal**, meaning the compiler "thinks" it's an animal and only resolves the methods declared in the **Animal** class.

**Actual (Real) Type of an Object**

But in memory, you actually have an object of type **Dog**. This object determines which method will be called when calling **makeSound()**.

**Illustration**

```java
    Animal animal = new Dog();
    animal.makeSound(); // Calls Dog.makeSound(), not Animal.makeSound()
```

**Important!** You won't be able to call methods specific to **Dog** through a base type reference (**Animal**) unless they're declared in the base class.

**Late (Dynamic) Binding**

This is magic that happens at runtime: when you call a method through a base type reference, the JVM looks at the actual object type and calls the "correct" implementation. This is **polymorphism in action**.

### 5. Practical Example: Polymorphism in an Application

Let's continue developing our sample application. Let's say we're writing a simple zoo simulation. We have a base class **Animal** and several of its descendants. We want all animals to be able to "make a sound," but we don't want to write separate code for each animal type.

#### Step 1: Base Class and Descendants

```java
class Animal {
    void makeSound(){
    System.out.println("Some sound...");
    }
}

class Dog extends Animal {
    @Override
    void makeSound(){
    System.out.println("Woof!");
    }
}

class Cat extends Animal {
    @Override
    void makeSound(){
    System.out.println("Meow!");
    }
}
```

#### Step 2: Animal Array

```java
Animal[] zoo = { new Dog(), new Cat(), new Animal() };
```

#### Step 3: Iterating and calling the method

```java
    for (Animal animal : zoo) {
    animal.makeSound();
    }
```

**Result of execution:**

```
Woof!
Meow!
Some kind of sound...
```

Note: we don't know in advance what exactly is in the array—but the program automatically parses it and calls the appropriate method.

### 6. Schematic representation of polymorphism

![Schematic_representation_of_polymorphism.png](Schematic_representation_of_polymorphism.png)

### 7. Another example: polymorphism in a real-world problem

Let's say you're writing a program to manage employees at a company. You have a base class, **Employee**, and two descendants: **Manager** and **Developer**. All employees can work (**work()**), but they do it differently.

```java
class Employee {
    void work(){
    System.out.println("The employee is working.");
    }
}

class Manager extends Employee {
    @Override
    void work(){
    System.out.println("The manager is holding a meeting.");
    }
}

class Developer extends Employee {
    @Override
    void work(){
    System.out.println("The developer is writing code.");
    }
}
```

Now you can do this:

```java
Employee[] staff = { new Manager(), new Developer(), new Employee() };

    for (Employee emp : staff) {
    emp.work();
    }
```

**Result:**

```
The manager holds a meeting.
The developer writes code.
The employee works.
```

### 8. When polymorphism DOESN'T work

Polymorphism only works for methods declared in the base class. If a subclass has its own unique method, you won't see it through a reference to the base type.

```java
class Dog extends Animal {
    void fetchStick(){
    System.out.println("The dog fetched the stick!");
    }
}

    Animal animal = new Dog();
    // animal.fetchStick(); // Compilation error! This method is not visible through Animal
```

To call a specific method, you need to cast the variable to the required type:

```java
    if (animal instanceof Dog){
    ((Dog) animal).fetchStick();
    }
```

But that's another story—the main point is: only methods declared in the base class are accessible through polymorphism.

### 9. Common Mistakes When Working with Polymorphism

**Error #1:** Expecting all subclass methods to be accessible through a base type reference. In fact, only those declared in the base class are accessible.

**Error #2:** Not using the **@Override** annotation when overriding a method. Without it, you can accidentally write a method with an incorrect signature, and then polymorphism won't work (the base class method won't be overridden).

**Error #3:** Attempting to call a specific method of a subclass without a type cast. The compiler won't allow it because it doesn't know what exactly is behind the base type reference.

**Error #4:** Confusion between **overloading** and **overriding**. Overloading is multiple methods with the same name and different parameters in the same class. Overriding is changing the behavior of a method in a subclass.
