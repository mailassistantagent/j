
import java.util.*;
import java.util.stream.*;

public class ass6 {

    static class Employee {
        String name, dept;
        double salary;

        Employee(String name, String dept, double salary) {
            this.name = name;
            this.dept = dept;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {

        List<Employee> list = Arrays.asList(
            new Employee("Amit", "IT", 50000),
            new Employee("Rahul", "IT", 60000),
            new Employee("Yash", "HR", 40000),
            new Employee("Neha", "Sales", 45000),
            new Employee("Riya", "IT", 70000)
        );

        // Average salary per department
        Map<String, Double> avg = list.stream()
            .collect(Collectors.groupingBy(
                e -> e.dept,
                Collectors.averagingDouble(e -> e.salary)));

        System.out.println("Average salary: " + avg);

        // Employee count per department
        Map<String, Long> count = list.stream()
            .collect(Collectors.groupingBy(
                e -> e.dept,
                Collectors.counting()));

        System.out.println("Department count: " + count);

        System.out.println("Highest: " +
            Collections.max(count.entrySet(),
                Map.Entry.comparingByValue()));

        System.out.println("Lowest: " +
            Collections.min(count.entrySet(),
                Map.Entry.comparingByValue()));

        // Filter employees by salary
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter salary threshold: ");
        double limit = sc.nextDouble();

        list.stream()
            .filter(e -> e.salary > limit)
            .forEach(e -> System.out.println(
                e.name + " " + e.salary));

        sc.close();
    }
}









































































































































































































































































































/*
====================================================
    ASSIGNMENT 6 - EMPLOYEE DATA INSIGHTS ENGINE
====================================================

AIM:
Perform employee data analysis using Java Streams
to calculate average salary per department,
department headcount and filter employees.

================== 1. COLLECTIONS ===================

A Collection is used to store and manage a group
of objects dynamically.

Important collection interfaces:

List  -> Ordered, allows duplicates.
Set   -> Does not allow duplicates.
Queue -> Stores elements for processing.
Map   -> Stores key-value pairs (separate interface
         in the Collections Framework).

Examples:

List<String> names = new ArrayList<>();
Set<Integer> ids = new HashSet<>();
Map<String, Integer> count = new HashMap<>();

List methods:

list.add(value);
list.get(index);
list.set(index, value);
list.remove(index);
list.size();
list.isEmpty();

================== 2. GENERICS ======================

Generics provide compile-time type safety.

Syntax:

List<Employee> list = new ArrayList<>();

<Employee> specifies that the list stores
Employee objects.

Map<String, Double> avg;

String -> Key type
Double -> Value type

Example:

IT -> 60000.0
HR -> 40000.0

Generics cannot directly use primitive types.

int     -> Integer
double  -> Double
long    -> Long
char    -> Character
boolean -> Boolean

These are called wrapper classes.

Autoboxing:
Automatic primitive to wrapper conversion.

Integer x = 10;

Unboxing:
Automatic wrapper to primitive conversion.

int y = x;

================== 3. ARRAYS.ASLIST =================

List<Employee> list = Arrays.asList(
    new Employee("Amit", "IT", 50000),
    new Employee("Rahul", "IT", 60000)
);

Arrays.asList() creates a fixed-size list.

Elements can be replaced, but elements cannot
be added or removed.

To create a resizable list:

List<Employee> list = new ArrayList<>();

list.add(new Employee("Amit", "IT", 50000));

================== 4. EMPLOYEE CLASS ================

static class Employee {
    String name, dept;
    double salary;

    Employee(String name, String dept, double salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }
}

Employee stores all related data in one object.

this.name -> Current object's instance variable
name      -> Constructor parameter

new Employee("Amit", "IT", 50000);

Creates an Employee object with initialized data.

static nested class allows object creation from
main() without creating an ass6 object.

================== 5. STREAM API ====================

Introduced in Java 8.

A Stream represents a sequence of elements that
can be processed using operations such as filtering,
mapping, sorting and aggregation.

Import:

import java.util.stream.*;

Creating a Stream:

list.stream();

Advantages:
- Reduces manual loops.
- Makes data processing more readable.
- Supports functional programming.
- Supports sequential and parallel processing.
- Allows chaining of multiple operations.

A Stream does not store data itself.
It processes data from an existing source.

Streams generally do not modify the original
collection unless explicit side effects are used.

A Stream cannot be reused after a terminal operation.

================== 6. STREAM PIPELINE ===============

A Stream pipeline has three parts:

Source -> Intermediate operations -> Terminal operation

Example:

list.stream()
    .filter(e -> e.salary > 50000)
    .forEach(e -> System.out.println(e.name));

Source:
list.stream()

Intermediate operation:
filter()

Terminal operation:
forEach()

INTERMEDIATE OPERATIONS:

filter()   -> Select matching elements.
map()      -> Transform elements.
sorted()   -> Sort elements.
distinct() -> Remove duplicates.
limit()    -> Restrict number of elements.
skip()     -> Skip initial elements.

TERMINAL OPERATIONS:

forEach()  -> Perform action on elements.
collect()  -> Collect processed results.
count()    -> Count elements.
reduce()   -> Combine elements into one result.
max()      -> Find maximum element.
min()      -> Find minimum element.

Intermediate operations are lazy.
Processing normally starts when a terminal
operation is called.

================== 7. LAMBDA EXPRESSIONS ============

A lambda expression is a concise way to implement
a functional interface.

Syntax:

(parameter) -> expression

(parameter) -> {
    statements;
}

Examples:

x -> x * 2
x -> x > 50
e -> e.name
e -> e.salary

Multiple parameters:

(a, b) -> a + b

Lambda with multiple statements:

e -> {
    System.out.println(e.name);
    System.out.println(e.salary);
}

Application:

e -> e.dept

Returns department of an Employee object.

e -> e.salary > 50000

Returns true if salary exceeds 50000.

The compiler can infer that e is an Employee
because the Stream contains Employee objects.

================== 8. FUNCTIONAL INTERFACES =========

A functional interface has exactly one abstract
method. It may also contain default/static methods.

Important functional interfaces:

Predicate<T>:
Accepts input and returns boolean.
Used by filter().

e -> e.salary > 50000

Function<T, R>:
Accepts input and returns a transformed value.
Used by map() and groupingBy().

e -> e.dept

Consumer<T>:
Accepts input and returns nothing.
Used by forEach().

e -> System.out.println(e.name)

Supplier<T>:
Accepts no input and returns a value.

() -> new ArrayList<>()

Comparator<T>:
Compares two objects for ordering.

(a, b) -> Double.compare(a.salary, b.salary)

================== 9. FILTER =======================

filter() selects elements satisfying a condition.

Syntax:

list.stream()
    .filter(e -> e.salary > 50000)
    .forEach(e -> System.out.println(e.name));

Equivalent traditional loop:

for(Employee e : list) {
    if(e.salary > 50000) {
        System.out.println(e.name);
    }
}

filter() returns a Stream containing only
matching elements.

It does not delete elements from the original list.

================== 10. MAP OPERATION ================

map() transforms each element into another value.

Example:

list.stream()
    .map(e -> e.name)
    .forEach(System.out::println);

Employee objects are transformed into names.

Difference:

filter() -> Selects elements.
map()    -> Transforms elements.

Do not confuse Stream.map() with the Map
collection interface.

mapToDouble() converts elements into a DoubleStream.

Example:

double sum = list.stream()
    .mapToDouble(e -> e.salary)
    .sum();

================== 11. METHOD REFERENCE =============

A method reference is shorthand for certain
lambda expressions.

Syntax:

ClassName::methodName

Example:

System.out::println

Equivalent to:

x -> System.out.println(x)

Other example:

String::length

Equivalent to:

s -> s.length()

================== 12. COLLECT AND COLLECTORS ========

collect() is a terminal operation used to
accumulate Stream elements into a result.

Collectors is a utility class providing
predefined collectors.

Examples:

Collectors.toList()
Collectors.toSet()
Collectors.counting()
Collectors.summingDouble()
Collectors.averagingDouble()
Collectors.groupingBy()

Store filtered employees in another list:

List<Employee> result = list.stream()
    .filter(e -> e.salary > 50000)
    .collect(Collectors.toList());

Difference:

Stream     -> Processes elements.
collect()  -> Performs accumulation.
Collectors -> Provides accumulation strategies.

================== 13. GROUPINGBY ===================

groupingBy() groups elements based on a property.

Syntax:

Collectors.groupingBy(classifier, downstream)

Classifier:
Decides which group an element belongs to.

Downstream collector:
Decides what operation to perform within each group.

Example:

Map<String, List<Employee>> groups = list.stream()
    .collect(Collectors.groupingBy(e -> e.dept));

Result:

IT    -> Amit, Rahul, Riya
HR    -> Yash
Sales -> Neha

Similar to GROUP BY in SQL.

================== 14. AVERAGE SALARY ===============

Map<String, Double> avg = list.stream()
    .collect(Collectors.groupingBy(
        e -> e.dept,
        Collectors.averagingDouble(e -> e.salary)));

Step-by-step:

1. list.stream() creates a Stream of employees.
2. collect() accumulates the results.
3. groupingBy(e -> e.dept) groups by department.
4. averagingDouble(e -> e.salary) calculates
   average salary within each department.

IT salaries:
50000, 60000, 70000

Average:
(50000 + 60000 + 70000) / 3 = 60000

Result:

{IT=60000.0, HR=40000.0, Sales=45000.0}

Equivalent SQL:

SELECT dept, AVG(salary)
FROM Employee
GROUP BY dept;

================== 15. DEPARTMENT HEADCOUNT =========

Map<String, Long> count = list.stream()
    .collect(Collectors.groupingBy(
        e -> e.dept,
        Collectors.counting()));

groupingBy() separates employees by department.
counting() counts employees within each group.

Result:

{IT=3, HR=1, Sales=1}

Why Long instead of Integer?

Collectors.counting() returns Long because
counts may exceed the int range.

Equivalent SQL:

SELECT dept, COUNT(*)
FROM Employee
GROUP BY dept;

================== 16. MAP AND MAP.ENTRY =============

A Map stores key-value pairs.

Map<String, Long> count = new HashMap<>();

count.put("IT", 3L);
count.put("HR", 1L);

count.get("IT");         // Returns 3
count.containsKey("HR"); // Returns true

Important methods:

put(key, value)
get(key)
remove(key)
containsKey(key)
keySet()
values()
entrySet()
size()

keySet()   -> All keys.
values()   -> All values.
entrySet() -> All key-value entries.

Each Map.Entry represents one key-value pair.

Example:

for(Map.Entry<String, Long> e : count.entrySet()) {
    System.out.println(e.getKey());
    System.out.println(e.getValue());
}

getKey()   -> Department name.
getValue() -> Employee count.

================== 17. MAX AND MIN ==================

Collections.max(
    count.entrySet(),
    Map.Entry.comparingByValue());

Collections.min(
    count.entrySet(),
    Map.Entry.comparingByValue());

Collections.max() finds the maximum element.
Collections.min() finds the minimum element.

count.entrySet() provides department-count pairs.

Map.Entry.comparingByValue() provides a Comparator
that compares entries using their values.

Input:

IT=3
HR=1
Sales=1

Highest: IT=3
Lowest: HR=1 or Sales=1

If multiple departments have the same minimum
count, this implementation returns only one.

To extract department name:

Map.Entry<String, Long> max =
    Collections.max(count.entrySet(),
                    Map.Entry.comparingByValue());

System.out.println(max.getKey());
System.out.println(max.getValue());

IMPORTANT:

Collections is a utility class.
Collection is an interface.

Arrays is a utility class for array operations.

================== 18. COMPARATOR ===================

Comparator defines custom object ordering.

Example:

list.stream()
    .sorted((a, b) -> Double.compare(a.salary, b.salary))
    .forEach(e -> System.out.println(e.name));

Comparator result:

Negative -> First object comes before second.
Zero     -> Both are equal in ordering.
Positive -> First object comes after second.

Ascending salary:

Comparator.comparingDouble(e -> e.salary)

For Employee objects, explicitly typed:

Comparator.comparingDouble((Employee e) -> e.salary)

Descending salary:

Comparator.comparingDouble(
    (Employee e) -> e.salary).reversed();

Comparable:
Defines natural ordering inside a class.

Comparator:
Defines external/custom ordering.

================== 19. OTHER STREAM OPERATIONS ======

Count employees:

long n = list.stream().count();

Total salary:

double sum = list.stream()
    .mapToDouble(e -> e.salary)
    .sum();

Average salary of all employees:

double avg = list.stream()
    .mapToDouble(e -> e.salary)
    .average()
    .orElse(0);

Highest salary:

double max = list.stream()
    .mapToDouble(e -> e.salary)
    .max()
    .orElse(0);

Distinct departments:

list.stream()
    .map(e -> e.dept)
    .distinct()
    .forEach(System.out::println);

Check whether any employee earns above 50000:

boolean found = list.stream()
    .anyMatch(e -> e.salary > 50000);

================== 20. OPTIONAL =====================

Optional represents a value that may or may not
be present.

Example:

list.stream()
    .mapToDouble(e -> e.salary)
    .average();

Returns OptionalDouble because the list could
be empty.

.orElse(0)

Returns the calculated average if present,
otherwise returns 0.

Useful methods:

isPresent()
orElse(defaultValue)
ifPresent(action)

Avoid calling get() on an empty Optional.

================== 21. SEQUENTIAL VS PARALLEL =======

Sequential Stream:

list.stream();

Processes elements sequentially.

Parallel Stream:

list.parallelStream();

May process elements concurrently across threads.

Parallel Streams may improve performance for
large suitable workloads, but are not always faster.

They require care when using shared mutable data.

For this assignment, sequential Streams are enough.

================== 22. DRY RUN ======================

Name    Department   Salary
Amit    IT           50000
Rahul   IT           60000
Yash    HR           40000
Neha    Sales        45000
Riya    IT           70000

Average salary:

IT    = 60000
HR    = 40000
Sales = 45000

Department headcount:

IT    = 3
HR    = 1
Sales = 1

Highest headcount: IT=3
Lowest headcount: HR=1 or Sales=1

Salary threshold input: 50000

Condition: salary > 50000

Amit  -> false (equal to threshold)
Rahul -> true
Yash  -> false
Neha  -> false
Riya  -> true

Filtered output:

Rahul 60000.0
Riya 70000.0

Using >= instead of > would also include Amit.

================== 23. ALGORITHM ====================

1. Define Employee class and constructor.
2. Create a List of Employee objects.
3. Create a Stream from the list.
4. Group by department and calculate average.
5. Group by department and count employees.
6. Find highest and lowest department counts.
7. Accept salary threshold using Scanner.
8. Filter employees using filter().
9. Display matching employees using forEach().

================== 24. COMPLEXITY ===================

n = Number of employees
d = Number of departments

Average calculation: O(n) expected
Department counting: O(n) expected
Highest/lowest:      O(d)
Filtering:           O(n)

Overall time complexity: O(n) expected
Employee list storage:   O(n)
Additional map storage:  O(d)

================== 25. VIVA QUESTIONS ===============

Q. What is the Stream API?
A Java API for processing sequences of elements.

Q. When were Streams introduced?
Java 8.

Q. Difference between Stream and Collection?
Collection stores data.
Stream processes data.

Q. Does Stream store data?
No.

Q. Can a Stream be reused?
No, not after a terminal operation.

Q. What is a lambda expression?
A concise implementation of a functional interface.

Q. What is a functional interface?
An interface with exactly one abstract method.

Q. What is a Predicate?
A functional interface returning boolean.

Q. What is a Consumer?
A functional interface accepting input and
returning no value.

Q. What is an intermediate operation?
An operation returning another Stream.

Q. What is a terminal operation?
An operation that consumes the Stream and
produces a result or side effect.

Q. What is lazy evaluation?
Intermediate operations are not executed until
the terminal operation triggers processing.

Q. Difference between map() and filter()?
map() transforms elements.
filter() selects matching elements.

Q. What is groupingBy()?
A collector that groups elements by a property.

Q. What is averagingDouble()?
A collector calculating the average of double values.

Q. What is counting()?
A collector counting elements and returning Long.

Q. Why use Map<String, Double>?
Department names are Strings and averages
are Double values.

Q. What is Map.Entry?
An individual key-value pair of a Map.

Q. What is entrySet()?
Returns a Set of Map entries.

Q. What is Comparator?
An interface defining custom object ordering.

Q. Difference between ArrayList and Arrays.asList()?
ArrayList is resizable.
Arrays.asList() returns a fixed-size list.

Q. What is a wrapper class?
An object representation of a primitive type.

Q. Difference between Collections and Collection?
Collections is a utility class.
Collection is an interface.

Q. Difference between Stream API and file streams?
Stream API processes sequences of data.
File streams perform input/output operations.

Q. Difference between forEach() and for loop?
forEach() applies an action to elements.
A for loop provides explicit iteration control.

Q. Is parallelStream() always faster?
No. Thread coordination can introduce overhead.

================== 26. COMMON MISTAKES ==============

1. Forgetting import java.util.stream.*;
2. Using int instead of Integer in generics.
3. Using Integer instead of Long for counting().
4. Confusing map() and Map.
5. Forgetting a terminal Stream operation.
6. Attempting to reuse a consumed Stream.
7. Using count.values() when department names
   are also required.
8. Confusing Collections.max() with Math.max().
9. Adding elements to an Arrays.asList() list.
10. Calling Collections.max() on an empty collection.

================== 27. LIMITATIONS ==================

- Employee data is predefined.
- No permanent data storage.
- Returns only one department in case of ties.
- Assumes employee list is not empty.
- Non-numeric salary input is not handled.
- Only departments with employees are considered.

================== 28. EXECUTION ====================

Filename: ass6.java

Compile:
javac ass6.java

Run:
java ass6

Requires Java 8 or later.
No external dependencies required.

====================================================
                 END OF ASSIGNMENT 6
====================================================
*/
