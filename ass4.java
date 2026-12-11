
import java.util.Scanner;

public class ass4 {

    interface Rentable {
        double calculateRent(int hours);
    }

    static abstract class Vehicle implements Rentable {
        String type;

        Vehicle(String type) {
            this.type = type;
        }
    }

    static class Car extends Vehicle {
        Car() {
            super("Car");
        }

        public double calculateRent(int hours) {
            return hours * 200;
        }
    }

    static class Bike extends Vehicle {
        Bike() {
            super("Bike");
        }

        public double calculateRent(int hours) {
            return hours * 80;
        }
    }

    static class Truck extends Vehicle {
        Truck() {
            super("Truck");
        }

        public double calculateRent(int hours) {
            return hours * 500;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Customer name: ");
        String name = sc.nextLine();

        System.out.print("1.Car 2.Bike 3.Truck: ");
        int ch = sc.nextInt();

        Vehicle v;

        if(ch == 1)
            v = new Car();
        else if(ch == 2)
            v = new Bike();
        else if(ch == 3)
            v = new Truck();
        else {
            System.out.println("Invalid vehicle");
            return;
        }

        System.out.print("Hours: ");
        int h = sc.nextInt();

        if(h <= 0) {
            System.out.println("Invalid hours");
            return;
        }

        System.out.printf("--- INVOICE ---%nCustomer: %s%nVehicle: %s%nHours: %d%nRent: Rs %.2f%n",
                name, v.type, h, v.calculateRent(h));
    }
}



































































































































































































































































































/*
====================================================
      ASSIGNMENT 4 - VEHICLE RENTAL SYSTEM
====================================================

AIM:
Implement a vehicle rental system using interfaces,
abstract classes, inheritance and polymorphism.

Calculate rent for Car, Bike and Truck based on
rental hours and generate a customer invoice.

================== 1. OOP CONCEPTS =================

Four pillars of Object-Oriented Programming:

Encapsulation:
Combining data and methods within a class and
controlling access to internal data.

Abstraction:
Hiding implementation details and exposing
essential functionality.

Inheritance:
Acquiring properties and methods from a parent
class using the extends keyword.

Polymorphism:
Same operation behaving differently depending
on the object or parameters.

This assignment mainly demonstrates abstraction,
inheritance and runtime polymorphism.

================== 2. INTERFACE ====================

An interface defines a contract that implementing
classes must follow.

Syntax:

interface Rentable {
    double calculateRent(int hours);
}

The method has no implementation here.
It only specifies what operation is required.

Interface abstract methods are implicitly
public and abstract.

Therefore:

double calculateRent(int hours);

is equivalent to:

public abstract double calculateRent(int hours);

A class implements an interface using:

class Car implements Rentable {
    public double calculateRent(int hours) {
        return hours * 200;
    }
}

An interface cannot be instantiated directly.

Rentable r = new Rentable();  // Invalid

However, an interface reference can refer to an
object of an implementing class.

Rentable r = new Car();       // Valid

A class can implement multiple interfaces.

class A implements B, C {
}

Modern Java interfaces can also contain default,
static and private methods with implementations.

Interface variables are implicitly:
public static final.

================== 3. ABSTRACT CLASS ===============

An abstract class is a class that cannot be
instantiated directly.

Syntax:

abstract class Vehicle {
    String type;

    Vehicle(String type) {
        this.type = type;
    }
}

Vehicle v = new Vehicle("Car");  // Invalid

An abstract class can contain:
- Instance variables
- Constructors
- Abstract methods
- Concrete methods
- Static methods

Abstract method:

abstract double calculateRent(int hours);

Concrete method:

void display() {
    System.out.println(type);
}

An abstract class does not necessarily need
to contain an explicitly declared abstract method.

In this assignment:

abstract class Vehicle implements Rentable

Vehicle implements Rentable but does not define
calculateRent().

This is allowed because Vehicle is abstract.

Its concrete subclasses must provide the missing
method implementation.

================== 4. INTERFACE VS ABSTRACT CLASS ===

Interface:
- Defines a contract.
- Cannot be instantiated.
- Does not have constructors.
- A class can implement multiple interfaces.
- Fields are constants.

Abstract class:
- Provides a common base for related classes.
- Cannot be instantiated.
- Can have constructors.
- Can store instance variables.
- A class can extend only one class.

Why use both?

Rentable defines the required rental operation.

Vehicle stores common vehicle information.

Car, Bike and Truck provide their own rental logic.

================== 5. INHERITANCE ===================

Inheritance allows a child class to acquire
accessible members of a parent class.

Syntax:

class Child extends Parent {
}

Application:

class Car extends Vehicle {
}

Vehicle -> Parent / Base / Superclass
Car     -> Child / Derived / Subclass

Car inherits the type variable from Vehicle.

Types of inheritance:

Single:
A -> B

Multilevel:
A -> B -> C

Hierarchical:
       A
     / | \
    B  C  D

This assignment uses hierarchical inheritance:

          Vehicle
         /   |   \
       Car  Bike  Truck

Java does not support multiple inheritance
through classes.

Multiple inheritance of type is supported
through interfaces.

Inheritance represents an IS-A relationship.

Car IS-A Vehicle.
Bike IS-A Vehicle.
Truck IS-A Vehicle.

================== 6. CONSTRUCTORS ==================

A constructor initializes an object.

Properties:
- Same name as the class.
- No return type.
- Called automatically when an object is created.
- Can be overloaded.
- Cannot be overridden.

Parent constructor:

Vehicle(String type) {
    this.type = type;
}

Child constructor:

Car() {
    super("Car");
}

When new Car() is executed:

1. Car constructor is invoked.
2. super("Car") calls Vehicle constructor.
3. Vehicle constructor initializes type.
4. Car object is ready.

Constructors are not inherited.

================== 7. THIS AND SUPER =================

this refers to the current object.

Vehicle(String type) {
    this.type = type;
}

this.type -> Instance variable
type      -> Constructor parameter

super refers to the immediate parent class.

Car() {
    super("Car");
}

super("Car") invokes the parent constructor.

Other uses:

super.method();   // Access parent method
super.variable;   // Access accessible parent field

Difference:

this  -> Current object
super -> Immediate parent class members

================== 8. METHOD OVERRIDING ==============

Method overriding occurs when a subclass provides
its own implementation of an inherited method.

In this assignment:

Car:
public double calculateRent(int hours) {
    return hours * 200;
}

Bike:
public double calculateRent(int hours) {
    return hours * 80;
}

Truck:
public double calculateRent(int hours) {
    return hours * 500;
}

All three methods have the same name and parameters
but different implementations.

Rules:
- Same method name and parameter list.
- Compatible return type.
- Cannot reduce inherited method visibility.
- Final methods cannot be overridden.
- Static methods are hidden, not overridden.

@Override annotation is optional but recommended.

@Override
public double calculateRent(int hours) {
    return hours * 200;
}

Why public?

The interface method is implicitly public.
The implementing method cannot have lower
accessibility.

================== 9. OVERLOADING VS OVERRIDING ======

Overloading:

Same method name, different parameter lists.

int rent(int h) {
    return h * 200;
}

int rent(int h, int rate) {
    return h * rate;
}

Resolved at compile time.

Overriding:

Same method signature in parent and child,
but different implementation.

Resolved at runtime for instance methods.

Overloading -> Compile-time polymorphism.
Overriding  -> Runtime polymorphism.

================== 10. RUNTIME POLYMORPHISM =========

Most important concept in this assignment.

Vehicle v;

if(ch == 1)
    v = new Car();
else if(ch == 2)
    v = new Bike();
else if(ch == 3)
    v = new Truck();

Vehicle is the reference type.

Car, Bike or Truck is the actual object type.

When we call:

v.calculateRent(h);

Java determines which implementation to execute
based on the actual object at runtime.

Example:

Vehicle v = new Car();
v.calculateRent(3);     // 600

v = new Bike();
v.calculateRent(3);     // 240

v = new Truck();
v.calculateRent(3);     // 1500

Same reference.
Same method call.
Different behavior.

This is called dynamic method dispatch.

================== 11. UPCASTING ====================

Assigning a child object to a parent reference
is called upcasting.

Vehicle v = new Car();

Upcasting happens automatically.

The reference can access methods declared or
inherited by its reference type.

Overridden methods execute according to the
actual object type.

Downcasting is the reverse:

Car c = (Car) v;

Incorrect downcasting may cause
ClassCastException.

Downcasting is not required in this assignment.

================== 12. STATIC NESTED CLASSES =========

Our program contains classes inside ass4:

public class ass4 {

    static abstract class Vehicle {
    }

    static class Car extends Vehicle {
    }
}

A class declared inside another class is a
nested class.

A static nested class can be instantiated without
creating an object of its enclosing class.

Therefore, inside static main(), we can write:

Car c = new Car();

Why use nested classes here?

1. Keep everything in one Java file.
2. Avoid class-name conflicts with other assignments.
3. Avoid package-related complications.
4. Make compilation and execution easy.

A top-level class cannot be declared static.

A nested interface is implicitly static.

================== 13. RENT CALCULATION ==============

Formula:

Rent = Rental hours * Hourly rate

Vehicle     Hourly Rate
Car         Rs. 200
Bike        Rs. 80
Truck       Rs. 500

Car for 3 hours:

return 3 * 200;

Result = Rs. 600

Each subclass stores its own rental logic
inside calculateRent().

int is used for whole-number rental hours.

double is used as the return type to support
decimal rental amounts if required later.

================== 14. SCANNER AND VALIDATION ========

Scanner sc = new Scanner(System.in);

String name = sc.nextLine();
int ch = sc.nextInt();
int h = sc.nextInt();

nextLine() reads the complete customer name.
nextInt() reads an integer.

Input validation:

if(h <= 0) {
    System.out.println("Invalid hours");
    return;
}

return exits the current method.

Since this return is inside main(), the
program terminates.

Difference:

break    -> Exits loop or switch.
continue -> Skips current loop iteration.
return   -> Exits current method.

Invalid vehicle choices are handled using else.

================== 15. FORMATTED OUTPUT =============

System.out.printf(
    "Customer: %s%nRent: Rs %.2f%n",
    name, v.calculateRent(h)
);

Format specifiers:

%s   -> String
%d   -> Integer
%f   -> Floating-point number
%.2f -> Two decimal places
%c   -> Character
%n   -> New line

Example:

System.out.printf("%.2f", 600.0);

Output:
600.00

printf() allows formatted customer invoices.

================== 16. COMPLETE WORKING =============

Step 1:
Declare Rentable interface with calculateRent().

Step 2:
Create abstract Vehicle class implementing
the Rentable interface.

Step 3:
Define Car, Bike and Truck subclasses.

Step 4:
Each subclass implements calculateRent()
according to its hourly rate.

Step 5:
Accept customer name and vehicle choice.

Step 6:
Create the appropriate vehicle object and
assign it to the Vehicle reference.

Step 7:
Accept and validate rental hours.

Step 8:
Call v.calculateRent(h).

Step 9:
Display customer invoice.

================== 17. DRY RUN ======================

Input:

Customer name: Yash Wagh
Vehicle choice: 2
Hours: 3

Execution:

Vehicle v;

v = new Bike();

Bike constructor:
super("Bike");

Vehicle constructor:
this.type = "Bike";

Method call:
v.calculateRent(3);

Bike implementation:
return 3 * 80;

Result:
240.0

OUTPUT:

--- INVOICE ---
Customer: Yash Wagh
Vehicle: Bike
Hours: 3
Rent: Rs 240.00

================== 18. TEST CASES ====================

Choice   Hours   Expected Result
  1        3      Rs. 600
  2        3      Rs. 240
  3        3      Rs. 1500
  4        3      Invalid vehicle
  1        0      Invalid hours
  2       -5      Invalid hours

================== 19. COMPLEXITY ====================

Creating object: O(1)
Selecting vehicle: O(1)
Calculating rent: O(1)
Displaying invoice: O(1)

Overall time complexity:  O(1)
Overall space complexity: O(1)

No loops, arrays or sorting are required.

================== 20. VIVA QUESTIONS ===============

Q. What is an interface?
A contract specifying operations that implementing
classes must provide.

Q. Can we create an interface object directly?
No.

Q. Can an interface contain constructors?
No.

Q. Can an interface have implemented methods?
Yes. Default, static and private methods.

Q. What is an abstract class?
A class that cannot be instantiated directly.

Q. Can an abstract class have a constructor?
Yes. It initializes the parent part of child objects.

Q. Can an abstract class have concrete methods?
Yes.

Q. Why is Vehicle abstract?
It represents common vehicle properties but
does not define a specific rental calculation.

Q. Why does Vehicle not implement calculateRent?
Because Vehicle is abstract. Concrete subclasses
provide the implementation.

Q. Why use an interface in this assignment?
To enforce a common rental calculation contract
for every rentable vehicle.

Q. Difference between extends and implements?
extends inherits from a class.
implements follows an interface contract.

Q. Which inheritance type is used here?
Hierarchical inheritance.

Q. What is runtime polymorphism?
Executing an overridden method based on the
actual object type at runtime.

Q. What is dynamic method dispatch?
Runtime selection of the appropriate overridden
instance method.

Q. Explain Vehicle v = new Car().
A parent reference refers to a child object.
This is upcasting.

Q. Can we write Car c = new Vehicle()?
No. Vehicle is abstract, and a parent object
cannot automatically be assigned to a child reference.

Q. What does super("Car") do?
Calls the Vehicle constructor with "Car".

Q. What does this.type = type do?
Assigns the parameter to the current object's field.

Q. Why is calculateRent() public?
Interface abstract methods are public, and overriding
cannot reduce their accessibility.

Q. Is @Override mandatory?
No, but it helps the compiler detect mistakes.

Q. Can we override constructors?
No.

Q. Can we overload constructors?
Yes.

Q. Can we implement multiple interfaces?
Yes.

Q. Can we extend multiple classes?
No, Java does not support that directly.

Q. What is the difference between abstraction
and encapsulation?

Abstraction:
Hides implementation complexity.

Encapsulation:
Groups data and methods and controls data access.

Q. Why are nested classes static?
To use them without creating an ass4 object.

Q. Can we add another vehicle type?
Yes.

class Bus extends Vehicle {
    Bus() {
        super("Bus");
    }

    public double calculateRent(int hours) {
        return hours * 700;
    }
}

Then add a corresponding choice in main().

This demonstrates extensibility.

================== 21. COMMON MISTAKES ==============

1. Using extends instead of implements for Rentable.
2. Creating an object of abstract Vehicle class.
3. Forgetting public in calculateRent().
4. Giving constructors a return type.
5. Forgetting super() with the required parameter.
6. Changing calculateRent() parameter types.
7. Confusing reference type and actual object type.
8. Forgetting to validate rental hours.
9. Declaring a top-level class as static.
10. Confusing overloading with overriding.

================== 22. LIMITATIONS ==================

- Only three predefined vehicle types.
- Fixed hourly rates.
- Accepts whole-number rental hours.
- Does not store invoices permanently.
- Non-numeric input is not handled.
- Scanner is not explicitly closed in this version.
- No vehicle availability or booking management.

================== 23. EXECUTION ====================

Filename: ass4.java

Compile:
javac ass4.java

Run:
java ass4

No external packages or dependencies are required.

====================================================
                 END OF ASSIGNMENT 4
====================================================
*/
