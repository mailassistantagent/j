JAVA PRACTICALS - SETUP AND RUN GUIDE
====================================
10 independent programs. Java 8 or newer JDK is required.
No packages, IDE, external JARs, Maven, Gradle, database or internet needed to run.
Every public class matches its filename exactly (case-sensitive on Ubuntu).
Each source file ends with a block comment explaining the logic and sample inputs.

1. CHECK JAVA ON UBUNTU
   java -version
   javac -version
   Both commands should work. If javac is missing, a JDK is needed.
   On Ubuntu, if you have permission and internet:
   sudo apt update
   sudo apt install default-jdk
   Without permission, use a JDK already installed or ask the lab administrator.

2. RUN ANY ONE FILE (UBUNTU, WINDOWS CMD, MACOS)
   Open terminal in the directory containing ass1.java.
   javac ass1.java
   java ass1
   Replace ass1 with ass2 through ass10 as needed.
   The .java extension is only used for javac, not for java.
   If compilation fails, fix that error before trying to run.
   The java command runs the generated .class file, so recompile after editing.
   On Windows, install a JDK and add its bin directory to PATH if necessary.
   Linux/macOS use ls to list files; Windows CMD uses dir.

3. COMPILE ALL FILES TOGETHER
   javac ass*.java
   java ass1
   Each class has a separate main method and nested helper classes.
   Do not compile both duplicate copies (root and Java/ folder) in one command.
   Work in either location, not both simultaneously.
   On Windows if wildcard compilation fails, compile one file at a time.

4. TEXT EDITOR ON UBUNTU
   nano ass1.java
   Ctrl+O, Enter: save. Ctrl+X: exit.
   cat ass1.java       (view code)
   javac ass1.java && java ass1
   Use a plain text editor; avoid accidentally saving as ass1.java.txt.
   Keep the class and filename identical. Do not insert a package declaration.

5. EXTRACT THE ZIP ON UBUNTU
   mkdir -p JavaPracticals
   unzip Java.zip -d JavaPracticals
   cd JavaPracticals
   ls
   javac ass1.java && java ass1
   If unzip is missing and python3 exists:
   python3 -m zipfile -e Java.zip JavaPracticals
   On Windows, use Extract All, then open CMD in the extracted folder.

6. GITHUB DOWNLOAD WITHOUT GIT (AFTER YOU UPLOAD THE REPO)
   Replace USERNAME, REPO and main as necessary. The examples are templates,
   not live download links. The repository must be public or authenticated.
   Download one program from the repository root:
   wget https://raw.githubusercontent.com/USERNAME/REPO/main/ass1.java
   javac ass1.java && java ass1
   Download the prepared ZIP from the repository root:
   wget https://raw.githubusercontent.com/USERNAME/REPO/main/Java.zip
   unzip Java.zip -d JavaPracticals
   Alternative if wget is absent:
   curl -fL https://raw.githubusercontent.com/USERNAME/REPO/main/Java.zip -o Java.zip
   Alternative for a complete repository archive:
   wget https://github.com/USERNAME/REPO/archive/refs/heads/main.zip
   unzip main.zip
   Only download files to a college machine if permitted.
   Keep an offline copy on your own device in case internet is unavailable.

7. ASSIGNMENT INDEX AND SAMPLE INPUT
   ass1 - Expense tracker: 2D arrays, loops, switch, daily/category totals.
     Input: 1, then 1 1 100; 1, then 2 2 50; 2; 3; 4.
   ass2 - Marks analyzer: arrays, subject statistics, topper, pass/fail.
     Input: 2 3, then Ana 80 90 70, then Ben 50 35 60.
   ass3 - Grades: Student class, objects, total, average, ranking.
     Input: 3 2, then Ana 80 90, Ben 90 95, Sam 40 50.
   ass4 - Rental: interface, abstract class, inheritance, polymorphism.
     Input on separate lines: Ana Smith, 2, 3.
   ass5 - Hospital: custom exception, validation, file read/write.
     Input on separate lines: 1, Fake Patient, 25, Cold, 2, 3.
     Creates patients.txt in working directory. Use fictional data only.
   ass6 - Employees: Stream API, groupingBy, average, count, filter.
     Input: 45000. Sample records built in.
   ass7 - Inventory: generic Map/List, CRUD, sorting, searching.
     Input: 1, 1, Pen 20 10, 1, 2, Book 5 100, 4, 5, 7, 8.
   ass8 - Movies: ArrayList, Comparator, filter, Map, printf.
     Input: SciFi. Sample records built in.
   ass9 - Banking: threads, shared object, synchronization, join.
     No input required. Unsafe result can vary; safe result is 1000.
   ass10 - Auction: ExecutorService, thread-safe list, synchronization, timestamps.
     No input required. Bid order can vary; sample winner is Ria (2000).
   For numeric input, spaces or Enter generally separate values. Name fields
   explicitly marked one word require a single word. Other input is line-based.

8. ASSUMPTIONS AND TESTING
   Ass1 ignores days with no recorded expenses. Ass2 uses pass mark 40 per subject.
   Ass3 uses an example grade scale based on average; ass4 uses sample hourly rates.
   Ass6, ass8 and ass10 use small built-in sample records for easy demonstration.
   All examples are educational, not production systems. Most menus expect valid
   numeric input; ass5 explicitly handles invalid numbers and file errors.
   Compiled each program independently and all together on JDK 21 using --release 8.
   Executed all ten with representative test inputs; output checks passed.
   Actual Java 8 runtime and your college machine were not available for testing.

# Java Programming Lab - Complete Revision Guide

A quick reference covering Java fundamentals, OOP,
Exception Handling, File Handling, Collections,
Generics, Streams, Multithreading and Modern Concurrency.

---

## Assignment Index

| No. | Assignment | Core Concepts |
|---|---|---|
| 1 | Expense Tracker | Arrays, Loops, Conditionals |
| 2 | Student Marks Analyzer | 2D Arrays, Nested Loops |
| 3 | Student Grade Management | Classes, Objects, Sorting |
| 4 | Vehicle Rental System | Interface, Inheritance, Polymorphism |
| 5 | Hospital Patient Manager | Exceptions, File Handling |
| 6 | Employee Data Insights | Streams, Lambda, Collectors |
| 7 | Inventory Manager | Collections, Generics, CRUD |
| 8 | Movie Rating Analyzer | HashMap, Comparator, Filtering |
| 9 | Banking Simulator | Threads, Synchronization |
| 10 | Auction Processing | ExecutorService, Concurrent Collections |

---

# 1. Java Fundamentals

Java is a high-level, class-based, object-oriented
and platform-independent programming language.

## JDK, JRE and JVM

- JDK: Development tools, compiler and runtime.
- JRE: Environment required to run Java programs.
- JVM: Executes Java bytecode.

Execution flow:

Java Source (.java)
    -> javac Compiler
    -> Bytecode (.class)
    -> JVM
    -> Output

Java is platform-independent because bytecode can
run on different platforms with compatible JVMs.

Java is not completely object-oriented because
it supports primitive data types.

## Basic Program

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}
```

- public: Accessible from other classes.
- static: Belongs to the class rather than an object.
- void: Does not return a value.
- main: Conventional program entry point.
- String[] args: Command-line arguments.

Compile:
```
javac Main.java
```

Execute:
```
java Main
```

Public class name must match the filename.

Java is case-sensitive.

---

# 2. Data Types and Variables

## Primitive Data Types

| Type | Size | Example |
|---|---|---|
| byte | 8 bits | 10 |
| short | 16 bits | 100 |
| int | 32 bits | 1000 |
| long | 64 bits | 100000L |
| float | 32 bits | 10.5f |
| double | 64 bits | 10.5 |
| char | 16 bits | 'A' |
| boolean | JVM-dependent storage | true |

Non-primitive/reference types:
String, Arrays, Classes, Interfaces.

```java
int age = 21;
double salary = 45000;
String name = "Yash";
boolean active = true;
```

## Variable Types

- Local: Declared inside a method or block.
- Instance: Separate value for each object.
- Static: Shared at class level.

Instance and static fields receive default values.
Local variables must be initialized before use.

## Type Casting

Widening (automatic):

```java
int x = 10;
double y = x;
```

Narrowing (explicit):

```java
double x = 10.8;
int y = (int) x;
```

Result: 10

Important:

```java
double avg = (double) total / subjects;
```

Without casting, integer division truncates decimals.

---

# 3. Operators

Arithmetic: +, -, *, /, %
Relational: >, <, >=, <=, ==, !=
Logical: &&, ||, !
Assignment: =, +=, -=, *=, /=
Increment/Decrement: ++, --

```java
x += 5;       // x = x + 5
x++;          // Increment by 1
```

Short-circuit evaluation:

- && stops when the left operand is false.
- || stops when the left operand is true.

```java
if(obj != null && obj.value > 10)
```

Prevents accessing a null object.

---

# 4. Scanner and Input

```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);

int x = sc.nextInt();
double d = sc.nextDouble();
String word = sc.next();
String line = sc.nextLine();

sc.close();
```

next() reads a single token.
nextLine() reads the remaining line.

After nextInt(), consume the remaining newline
before reading a complete name:

```java
int age = sc.nextInt();
sc.nextLine();
String name = sc.nextLine();
```

Input validation:

```java
if(sc.hasNextInt()) {
    int x = sc.nextInt();
}
```

Invalid input may cause InputMismatchException.

---

# 5. Control Statements

## If-Else

```java
if(marks >= 75)
    System.out.println("Distinction");
else if(marks >= 40)
    System.out.println("Pass");
else
    System.out.println("Fail");
```

## Switch

```java
switch(ch) {
    case 1:
        System.out.println("Add");
        break;
    case 2:
        System.out.println("Display");
        break;
    default:
        System.out.println("Invalid");
}
```

Without break, traditional switch cases may
fall through into subsequent cases.

## Loops

```java
for(int i = 0; i < 10; i++) {
    System.out.println(i);
}
```

```java
while(condition) {
    // statements
}
```

```java
do {
    // statements
} while(condition);
```

Do-while executes at least once, making it
suitable for menu-driven programs.

## Enhanced For Loop

```java
for(int x : arr)
    System.out.println(x);
```

- break: Exit loop or switch.
- continue: Skip current loop iteration.
- return: Exit current method.

---

# 6. Arrays

An array is a fixed-size collection of elements
of the same type.

## One-Dimensional Array

```java
int[] arr = new int[5];
int[] marks = {80, 90, 70};

marks[0] = 95;
System.out.println(marks.length);
```

Index starts from 0.
Last index is length - 1.

Default array values:

- int: 0
- double: 0.0
- boolean: false
- Reference types: null

## Two-Dimensional Array

```java
int[][] marks = new int[3][4];

marks[0][1] = 90;
```

3 rows, 4 columns.

```java
for(int i = 0; i < marks.length; i++) {
    for(int j = 0; j < marks[i].length; j++) {
        System.out.println(marks[i][j]);
    }
}
```

## Jagged Array

Rows can have different lengths.

```java
int[][] arr = {{1,2}, {3,4,5}};
```

## Sum, Average, Maximum and Minimum

```java
int sum = 0;

for(int x : arr)
    sum += x;

double avg = (double) sum / arr.length;
```

Assuming array is not empty:

```java
int max = arr[0];
int min = arr[0];

for(int x : arr) {
    if(x > max) max = x;
    if(x < min) min = x;
}
```

Linear traversal: O(n).
Array access by index: O(1).

## Common Array Methods

```java
Arrays.sort(arr);
Arrays.toString(arr);
Arrays.equals(arr1, arr2);
Arrays.copyOf(arr, 10);
```

Import java.util.Arrays.

---

# 7. Strings

String represents a sequence of characters.

Strings are immutable: their contents cannot
be changed after creation.

```java
String s = "Hello Java";
```

Important methods:

```java
s.length();
s.charAt(0);
s.substring(0, 5);
s.toUpperCase();
s.toLowerCase();
s.trim();
s.contains("Java");
s.startsWith("Hello");
s.endsWith("Java");
s.replace("Java", "World");
s.split(" ");
s.isEmpty();
```

## String Comparison

```java
s.equals("Hello Java");
s.equalsIgnoreCase("hello java");
```

== compares object references.
equals() compares String contents.

## StringBuilder

Mutable sequence of characters.

```java
StringBuilder sb = new StringBuilder("Hello");

sb.append(" Java");
sb.insert(0, "Hi ");
sb.reverse();

String result = sb.toString();
```

## String vs StringBuilder vs StringBuffer

| Type | Mutable | Synchronization |
|---|---|---|
| String | No | Immutable |
| StringBuilder | Yes | No |
| StringBuffer | Yes | Synchronized methods |

StringBuilder is useful for repeated modifications.

## String Conversion

```java
int x = Integer.parseInt("123");
double d = Double.parseDouble("12.5");

String s = String.valueOf(123);
```

Invalid numeric strings cause NumberFormatException.

---

# 8. Object-Oriented Programming

Four pillars:

1. Encapsulation
2. Abstraction
3. Inheritance
4. Polymorphism

## Class and Object

Class: Blueprint defining data and behavior.
Object: Instance of a class.

```java
class Student {
    String name;
    int marks;

    void display() {
        System.out.println(name);
    }
}

Student s = new Student();
s.name = "Yash";
s.display();
```

Every object has its own instance variables.

## Constructors

Used to initialize objects.

```java
class Student {
    String name;

    Student(String name) {
        this.name = name;
    }
}
```

- Same name as class.
- No return type.
- Automatically called during object creation.
- Can be overloaded.
- Cannot be overridden.
- Not inherited.

Java supplies a default no-argument constructor
only when no constructor is explicitly declared.

## this Keyword

Refers to the current object.

```java
this.name = name;
```

this.name is the instance variable.
name is the local parameter.

## static Keyword

Static members belong to the class.

```java
static int count = 0;

static void show() {
    System.out.println(count);
}
```

Instance members belong to individual objects.

Static methods cannot directly access instance
members without an object reference.

## final Keyword

```java
final int MAX = 100;
```

- final variable: Cannot be reassigned.
- final method: Cannot be overridden.
- final class: Cannot be extended.

A final object reference cannot be reassigned,
but the object's contents may still be mutable.

---

# 9. Access Modifiers and Encapsulation

| Modifier | Same Class | Same Package | External Subclass | Everywhere |
|---|---|---|---|---|
| private | Yes | No | No | No |
| default | Yes | Yes | No | No |
| protected | Yes | Yes | Yes* | No |
| public | Yes | Yes | Yes | Yes |

*Protected access outside the package has
additional inheritance-related restrictions.

Encapsulation groups data and methods and
controls access to internal state.

```java
class Account {
    private int balance;

    public void setBalance(int b) {
        if(b >= 0)
            balance = b;
    }

    public int getBalance() {
        return balance;
    }
}
```

Getter retrieves data.
Setter modifies data with optional validation.

---

# 10. Inheritance

Inheritance allows a subclass to acquire
accessible members of a parent class.

```java
class Vehicle {
    String type;
}

class Car extends Vehicle {
    int speed;
}
```

Types:

- Single: A -> B
- Multilevel: A -> B -> C
- Hierarchical: A -> B, A -> C
- Multiple: Supported through interfaces.
- Hybrid: Achievable using interfaces.

Java does not support extending multiple classes.

## super Keyword

Accesses immediate parent class members.

```java
class Vehicle {
    Vehicle(String name) {
        System.out.println(name);
    }
}

class Car extends Vehicle {
    Car() {
        super("Car");
    }
}
```

super() calls parent constructor.
super.method() accesses a parent method.

## IS-A and HAS-A

Inheritance represents IS-A:

Car IS-A Vehicle.

Composition represents HAS-A:

Car HAS-A Engine.

```java
class Car {
    Engine engine = new Engine();
}
```

---

# 11. Polymorphism

One operation can have multiple forms.

## Method Overloading

Same method name, different parameter lists.

```java
int add(int a, int b) {
    return a + b;
}

double add(double a, double b) {
    return a + b;
}
```

Compile-time polymorphism.

Changing only return type is not sufficient
for overloading.

## Method Overriding

Subclass provides its own implementation
of an inherited instance method.

```java
class Animal {
    void sound() {
        System.out.println("Sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}
```

Runtime polymorphism:

```java
Animal a = new Dog();
a.sound();
```

Output: Bark

This is dynamic method dispatch.

Rules:

- Same method name and parameter types.
- Compatible return type.
- Cannot reduce visibility.
- final methods cannot be overridden.
- Static methods are hidden, not overridden.

## Upcasting and Downcasting

```java
Animal a = new Dog();  // Upcasting

Dog d = (Dog) a;       // Downcasting
```

Incorrect downcasting may cause ClassCastException.

Safe checking:

```java
if(a instanceof Dog) {
    Dog d = (Dog) a;
}
```

---

# 12. Abstraction

Abstraction hides implementation details
and exposes essential operations.

## Abstract Class

```java
abstract class Vehicle {
    String type;

    abstract double rent(int hours);

    void display() {
        System.out.println(type);
    }
}
```

Cannot instantiate an abstract class directly.

Can contain:

- Constructors
- Instance variables
- Abstract methods
- Concrete methods

## Interface

```java
interface Rentable {
    double calculateRent(int hours);
}

class Car implements Rentable {
    public double calculateRent(int hours) {
        return hours * 200;
    }
}
```

Interface abstract methods are implicitly
public and abstract.

Interface fields are implicitly
public, static and final.

Interfaces can also contain default and
static methods (Java 8+) and private methods
(Java 9+).

## Interface vs Abstract Class

| Feature | Interface | Abstract Class |
|---|---|---|
| Constructor | No | Yes |
| Instance fields | No | Yes |
| Abstract methods | Yes | Yes |
| Concrete methods | Yes | Yes |
| Direct instantiation | No | No |
| Multiple inheritance | Multiple interfaces | One superclass |
| Keyword | implements | extends |

---

# 13. Objects, References and Memory

```java
Student a = new Student();
Student b = a;
```

Both references point to the same object.

Changing b.name also changes the name
observed through a.

## Array of Objects

```java
Student[] arr = new Student[5];

for(int i = 0; i < arr.length; i++) {
    arr[i] = new Student();
}
```

new Student[5] creates five null references,
not five Student objects.

## Memory

Heap:
Generally stores objects and arrays.

Stack:
Contains method frames and local variables.

Garbage Collection:
Automatically reclaims unreachable objects.

Java passes arguments by value, including
copies of object reference values.

---

# 14. Exception Handling

An exception interrupts normal execution flow.

## Exception Hierarchy

Throwable
  |
  |-- Error
  |
  |-- Exception
        |
        |-- IOException
        |-- SQLException
        |-- RuntimeException
              |-- ArithmeticException
              |-- NullPointerException
              |-- InputMismatchException

## Checked vs Unchecked Exceptions

Checked:
Must be handled or declared.

Examples:
IOException, SQLException, InterruptedException.

Unchecked:
No compiler requirement to handle or declare.

Examples:
NullPointerException, ArithmeticException,
ArrayIndexOutOfBoundsException.

## Try-Catch-Finally

```java
try {
    int x = 0;
    System.out.println(10 / x);
}
catch(ArithmeticException e) {
    System.out.println(e.getMessage());
}
finally {
    System.out.println("Completed");
}
```

finally normally executes regardless of whether
an exception occurs.

## throw vs throws

throw explicitly throws an exception.

```java
throw new Exception("Invalid data");
```

throws declares possible exceptions.

```java
void read() throws IOException {
}
```

## Custom Exception

```java
class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}
```

```java
static void validate(int age)
        throws InvalidAgeException {

    if(age < 0)
        throw new InvalidAgeException("Invalid age");
}
```

Extending Exception creates a checked exception.
Extending RuntimeException creates an unchecked one.

## Multiple Catch Blocks

```java
try {
    // Risky operations
}
catch(IOException e) {
    System.out.println("File error");
}
catch(Exception e) {
    System.out.println("Other error");
}
```

Specific exceptions must appear before
more general parent exception types.

---

# 15. File Handling

Import:

```java
import java.io.*;
```

File handling provides persistent storage.

## Write to File

```java
try(FileWriter fw = new FileWriter("data.txt", true)) {
    fw.write("Hello\n");
}
catch(IOException e) {
    System.out.println(e.getMessage());
}
```

true enables append mode.
false/default overwrites existing content.

## Read from File

```java
try(BufferedReader br = new BufferedReader(
        new FileReader("data.txt"))) {

    String line;

    while((line = br.readLine()) != null) {
        System.out.println(line);
    }
}
catch(IOException e) {
    System.out.println(e.getMessage());
}
```

readLine() returns null at EOF.

## File Class

```java
File f = new File("data.txt");

f.exists();
f.getName();
f.length();
f.isFile();
f.isDirectory();
```

## Byte Streams vs Character Streams

Byte streams:
FileInputStream, FileOutputStream.
Used for binary data.

Character streams:
FileReader, FileWriter.
Used for text data.

BufferedReader and BufferedWriter reduce
frequent underlying I/O operations.

## Try-With-Resources

```java
try(FileWriter fw = new FileWriter("data.txt")) {
    fw.write("Hello");
}
```

Automatically closes resources, including
when exceptions occur.

Resources must implement AutoCloseable.

---

# 16. Collections Framework

Collections store and manipulate groups of objects.

Hierarchy:

Iterable
  |
Collection
  |-- List
  |     |-- ArrayList
  |     |-- LinkedList
  |
  |-- Set
  |     |-- HashSet
  |     |-- TreeSet
  |     |-- LinkedHashSet
  |
  |-- Queue
        |-- PriorityQueue
        |-- Deque

Map (separate interface)
  |-- HashMap
  |-- TreeMap
  |-- LinkedHashMap

## Collection Comparison

| Collection | Duplicates | Ordering |
|---|---|---|
| ArrayList | Yes | List order |
| LinkedList | Yes | List order |
| HashSet | No | Not guaranteed |
| TreeSet | No | Sorted |
| LinkedHashSet | No | Insertion order |
| PriorityQueue | Yes | Priority at head |
| HashMap | Unique keys | Not guaranteed |
| TreeMap | Unique keys | Sorted keys |
| LinkedHashMap | Unique keys | Insertion order by default |

PriorityQueue iteration is not necessarily
in priority order.

Collection: Interface.
Collections: Utility class.
Arrays: Array utility class.

---

# 17. ArrayList

```java
ArrayList<Integer> list = new ArrayList<>();

list.add(10);
list.add(20);
list.add(30);

list.get(0);
list.set(0, 50);
list.remove(0);
list.size();
list.contains(20);
list.isEmpty();
list.clear();
```

ArrayList uses a resizable internal array.

Array vs ArrayList:

- Array has fixed size.
- ArrayList has dynamic size.
- Arrays can directly store primitives.
- ArrayList stores objects.

Important:

```java
list.remove(1);
```

Removes element at index 1.

```java
list.remove(Integer.valueOf(1));
```

Removes the first occurrence of value 1.

## ArrayList of Objects

```java
List<Student> list = new ArrayList<>();

list.add(new Student("Yash"));

for(Student s : list)
    System.out.println(s.name);
```

---

# 18. LinkedList, Set and Queue

## LinkedList

```java
LinkedList<Integer> list = new LinkedList<>();

list.addFirst(10);
list.addLast(20);
list.removeFirst();
list.removeLast();
```

Uses linked nodes.
Random index access is O(n).

## HashSet

```java
Set<Integer> set = new HashSet<>();

set.add(10);
set.add(10);
set.add(20);

set.contains(10);
set.remove(20);
```

Duplicates are ignored.

## Queue

```java
Queue<Integer> q = new LinkedList<>();

q.offer(10);
q.offer(20);

q.peek();
q.poll();
```

offer(): Insert.
peek(): Inspect head without removal.
poll(): Retrieve and remove head.

peek() and poll() return null when empty.

## PriorityQueue

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();

pq.offer(30);
pq.offer(10);
pq.offer(20);

System.out.println(pq.poll());
```

Output: 10

Default ordering places the smallest element
at the head for naturally ordered integers.

---

# 19. HashMap

Stores key-value pairs.

```java
Map<String, Integer> map = new HashMap<>();

map.put("IT", 10);
map.put("HR", 5);

map.get("IT");
map.containsKey("HR");
map.remove("HR");
map.size();
```

Keys must be unique.
Values may be duplicated.

Putting an existing key replaces its value.

## Traversal

```java
for(String k : map.keySet())
    System.out.println(k);
```

```java
for(int v : map.values())
    System.out.println(v);
```

```java
for(Map.Entry<String, Integer> e : map.entrySet()) {
    System.out.println(e.getKey() + " " + e.getValue());
}
```

## Frequency Counting

```java
map.put(word, map.getOrDefault(word, 0) + 1);
```

## Highest Object Per Category

```java
Map<String, Movie> best = new HashMap<>();

for(Movie m : movies) {
    if(!best.containsKey(m.genre) ||
       m.rating > best.get(m.genre).rating) {
        best.put(m.genre, m);
    }
}
```

Useful for Assignment 8.

HashMap uses hashing for efficient lookup.
Expected insertion and lookup: O(1).

---

# 20. Generics

Generics provide compile-time type safety.

```java
List<String> names = new ArrayList<>();
List<Integer> marks = new ArrayList<>();
Map<String, Double> avg = new HashMap<>();
```

Generics cannot directly use primitive types.

| Primitive | Wrapper |
|---|---|
| int | Integer |
| double | Double |
| long | Long |
| float | Float |
| char | Character |
| boolean | Boolean |

Autoboxing:

```java
Integer x = 10;
```

Unboxing:

```java
int y = x;
```

## Generic Class

```java
class Box<T> {
    T value;

    void set(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}
```

```java
Box<Integer> b = new Box<>();
b.set(10);
```

## Generic Method

```java
static <T> void display(T value) {
    System.out.println(value);
}
```

---

# 21. Iterator

Used to traverse collections.

```java
Iterator<Integer> it = list.iterator();

while(it.hasNext()) {
    int x = it.next();
    System.out.println(x);
}
```

Safe deletion:

```java
Iterator<Integer> it = list.iterator();

while(it.hasNext()) {
    if(it.next() == 10)
        it.remove();
}
```

Alternative:

```java
list.removeIf(x -> x == 10);
```

Direct structural modification during normal
iteration may cause ConcurrentModificationException.

---

# 22. Sorting and Comparator

## Sorting Primitive Arrays

```java
Arrays.sort(arr);
```

## Sorting Collections

```java
Collections.sort(list);

Collections.reverse(list);
```

## Comparator

Defines custom ordering.

```java
list.sort((a,b) -> Integer.compare(a.id, b.id));
```

Sort by price:

```java
list.sort(Comparator.comparingDouble(p -> p.price));
```

Sort by quantity:

```java
list.sort(Comparator.comparingInt(p -> p.qty));
```

Descending order:

```java
list.sort((a,b) -> Double.compare(b.price, a.price));
```

Comparator return values:

Negative: First element comes before second.
Zero: Equal in ordering.
Positive: First element comes after second.

## Comparable

Defines natural ordering inside a class.

```java
class Student implements Comparable<Student> {
    int marks;

    public int compareTo(Student s) {
        return Integer.compare(marks, s.marks);
    }
}
```

| Comparable | Comparator |
|---|---|
| compareTo() | compare() |
| Natural ordering | Custom ordering |
| Implemented in class | Can be defined externally |
| One natural ordering | Multiple sorting criteria |

---

# 23. Lambda Expressions

Introduced in Java 8.

A concise implementation of a functional interface.

Syntax:

```java
x -> x * 2

x -> x > 10

(a,b) -> a + b

() -> System.out.println("Hello")
```

Examples:

```java
list.forEach(x -> System.out.println(x));

list.removeIf(x -> x < 10);
```

## Functional Interfaces

A functional interface has exactly one
abstract method.

| Interface | Purpose |
|---|---|
| Predicate<T> | Input -> boolean |
| Function<T,R> | Input -> result |
| Consumer<T> | Input -> no result |
| Supplier<T> | No input -> result |
| Runnable | Task without result |
| Callable<T> | Task returning result |
| Comparator<T> | Compare two objects |

## Method Reference

```java
System.out::println
```

Equivalent to:

```java
x -> System.out.println(x)
```

---

# 24. Stream API

Introduced in Java 8.

Streams process elements from a data source
without requiring explicit iteration.

Collection stores data.
Stream processes data.

Stream pipeline:

Source -> Intermediate Operations -> Terminal Operation

```java
list.stream()
    .filter(x -> x > 10)
    .forEach(System.out::println);
```

## Intermediate Operations

- filter(): Select matching elements.
- map(): Transform elements.
- sorted(): Sort elements.
- distinct(): Remove duplicates.
- limit(): Restrict result size.
- skip(): Skip elements.

Intermediate operations are lazy.

## Terminal Operations

- collect()
- forEach()
- count()
- reduce()
- min()
- max()
- anyMatch()
- allMatch()

A stream cannot be reused after a terminal
operation.

## Filter

```java
list.stream()
    .filter(e -> e.salary > 50000)
    .forEach(e -> System.out.println(e.name));
```

## Map

```java
list.stream()
    .map(e -> e.name)
    .forEach(System.out::println);
```

filter selects elements.
map transforms elements.

## Collect Results

```java
List<Employee> result = list.stream()
    .filter(e -> e.salary > 50000)
    .collect(Collectors.toList());
```

## Sum and Average

```java
double sum = list.stream()
    .mapToDouble(e -> e.salary)
    .sum();

double avg = list.stream()
    .mapToDouble(e -> e.salary)
    .average()
    .orElse(0);
```

## Reduce

```java
int sum = list.stream()
    .reduce(0, (a,b) -> a+b);
```

Combines elements into a single result.

## Grouping By

```java
Map<String, Double> avg = list.stream()
    .collect(Collectors.groupingBy(
        e -> e.dept,
        Collectors.averagingDouble(e -> e.salary)));
```

Similar to SQL GROUP BY.

## Count Per Group

```java
Map<String, Long> count = list.stream()
    .collect(Collectors.groupingBy(
        e -> e.dept,
        Collectors.counting()));
```

## Find Maximum Map Entry

```java
Collections.max(
    count.entrySet(),
    Map.Entry.comparingByValue());
```

## Optional

Represents a value that may be absent.

```java
Optional<Integer> max = list.stream().max(
    Integer::compareTo);

int result = max.orElse(0);
```

Useful methods:

isPresent()
orElse()
ifPresent()

## Parallel Streams

```java
list.parallelStream()
    .forEach(System.out::println);
```

May process elements concurrently.
Not always faster than sequential streams.
Avoid unsafe shared mutable state.

---

# 25. Multithreading

Process: Program under execution.
Thread: Independent execution path in a process.

Threads share process memory but have
individual execution stacks.

Concurrency:
Multiple tasks make progress during
overlapping periods.

Parallelism:
Tasks execute simultaneously.

## Create Thread by Extending Thread

```java
class Task extends Thread {
    public void run() {
        System.out.println("Running");
    }
}

Task t = new Task();
t.start();
```

## Implement Runnable

```java
class Task implements Runnable {
    public void run() {
        System.out.println("Running");
    }
}

Thread t = new Thread(new Task());
t.start();
```

## Using Lambda

```java
Thread t = new Thread(() -> {
    System.out.println("Running");
});

t.start();
```

## start() vs run()

start(): Starts a new thread.
run(): Direct call executes in current thread.

A Thread can only be started once.

## Thread Lifecycle

NEW
RUNNABLE
BLOCKED
WAITING
TIMED_WAITING
TERMINATED

## Thread Methods

```java
t.start();
t.join();
t.isAlive();
t.interrupt();
t.getName();

Thread.sleep(1000);
Thread.yield();
Thread.currentThread();
```

join(): Waits for thread termination.
sleep(): Pauses current thread.
yield(): Gives scheduler a hint.

sleep() and join() can throw InterruptedException.

---

# 26. Synchronization and Race Conditions

Race condition:
Result depends on unpredictable execution
order of concurrent operations.

Example:

Two threads read balance = 1000.

T1 adds 100 and writes 1100.
T2 subtracts 50 using old balance and writes 950.

Expected: 1050
Actual: 950

One update is lost.

## Critical Section

Code accessing shared data that must
be protected from conflicting access.

## Synchronized Method

```java
synchronized void deposit(int amount) {
    balance += amount;
}
```

Only one thread can hold the same object's
monitor at a time.

## Synchronized Block

```java
void deposit(int amount) {
    synchronized(this) {
        balance += amount;
    }
}
```

## Instance Lock vs Class Lock

```java
synchronized void method() {}
```

Locks current object.

```java
static synchronized void method() {}
```

Locks associated Class object.

## Atomicity

An atomic operation behaves as one indivisible
operation with respect to other threads.

balance++ is NOT atomic.

It involves read, modify and write.

## volatile

```java
volatile boolean running = true;
```

Provides memory visibility guarantees.

volatile does not make compound updates
such as balance++ atomic.

## AtomicInteger

```java
AtomicInteger count = new AtomicInteger(0);

count.incrementAndGet();
count.addAndGet(10);
count.get();
```

Import java.util.concurrent.atomic.AtomicInteger.

Provides atomic operations for integer values.

---

# 27. Thread Coordination

## wait(), notify(), notifyAll()

Defined in Object class.

```java
synchronized(lock) {
    while(!condition) {
        lock.wait();
    }
}
```

```java
synchronized(lock) {
    condition = true;
    lock.notifyAll();
}
```

wait():
Releases the monitor and waits.

notify():
Wakes one waiting thread.

notifyAll():
Wakes all waiting threads on the monitor.

The awakened threads must reacquire the lock.

Always call these methods while holding
the corresponding monitor.

## sleep vs wait

| sleep() | wait() |
|---|---|
| Thread method | Object method |
| Does not release monitor | Releases specified monitor |
| Timed pause | Waits for condition/notification |
| No monitor ownership required | Requires monitor ownership |

## Deadlock

Thread 1 holds A and waits for B.
Thread 2 holds B and waits for A.

Neither can proceed.

Prevention:
Acquire locks in consistent order.

## Starvation

A thread repeatedly fails to acquire
required resources.

## Livelock

Threads remain active but fail to make progress.

---

# 28. Executor Framework

Higher-level API for concurrent task management.

```java
import java.util.concurrent.*;
```

## Fixed Thread Pool

```java
ExecutorService ex =
    Executors.newFixedThreadPool(3);

ex.submit(() -> System.out.println("Task 1"));
ex.submit(() -> System.out.println("Task 2"));

ex.shutdown();
ex.awaitTermination(1, TimeUnit.MINUTES);
```

Advantages:

- Reuses worker threads.
- Reduces thread creation overhead.
- Controls concurrent worker count.
- Simplifies task scheduling.

## Types of Executors

```java
Executors.newFixedThreadPool(3);

Executors.newSingleThreadExecutor();

Executors.newCachedThreadPool();

Executors.newScheduledThreadPool(2);
```

Fixed: Fixed maximum worker count.
Single: One worker.
Cached: Creates/reuses workers as needed.
Scheduled: Delayed and periodic tasks.

## shutdown() vs shutdownNow()

shutdown():
Rejects new tasks and allows submitted tasks
to complete.

shutdownNow():
Attempts to interrupt running tasks and returns
tasks that have not started.

Neither guarantees immediate termination.

## awaitTermination()

```java
if(!ex.awaitTermination(1, TimeUnit.MINUTES)) {
    ex.shutdownNow();
}
```

Waits for termination until timeout.

Returns true if terminated, false if timed out.

---

# 29. Runnable, Callable and Future

Runnable:
No returned result.

```java
Runnable r = () -> System.out.println("Task");
```

Callable:
Returns a result and may throw checked exceptions.

```java
Callable<Integer> c = () -> 10 + 20;
```

Future:

```java
Future<Integer> f = ex.submit(c);

int result = f.get();
```

get() waits for result.

Other methods:

```java
f.isDone();
f.cancel(true);
f.isCancelled();
```

## execute() vs submit()

execute():
Accepts Runnable, does not return Future.

submit():
Accepts Runnable or Callable and returns Future.

## Runnable vs Callable

| Runnable | Callable |
|---|---|
| run() | call() |
| Returns void | Returns result |
| Cannot declare checked exceptions | Can throw checked exceptions |

---

# 30. Thread-Safe Collections

ArrayList and HashMap are not thread-safe
by default.

## Synchronized List

```java
List<String> list =
    Collections.synchronizedList(new ArrayList<>());
```

External synchronization is needed for
iteration when concurrent mutation is possible.

```java
synchronized(list) {
    for(String s : list)
        System.out.println(s);
}
```

## ConcurrentHashMap

```java
Map<String, Integer> map =
    new ConcurrentHashMap<>();

map.put("A", 10);
```

## ConcurrentLinkedQueue

```java
Queue<String> q = new ConcurrentLinkedQueue<>();

q.offer("Bid 1000");
q.poll();
```

## CopyOnWriteArrayList

```java
List<String> list = new CopyOnWriteArrayList<>();
```

Useful when reads are frequent and writes
are relatively infrequent.

Thread-safe collections do not automatically
protect unrelated shared variables or
multi-step compound operations.

---

# 31. Virtual Threads

Standard feature introduced in Java 21.

Lightweight threads managed by the JVM.

```java
Thread t = Thread.startVirtualThread(() -> {
    System.out.println("Virtual thread");
});

t.join();
```

Virtual thread executor:

```java
ExecutorService ex =
    Executors.newVirtualThreadPerTaskExecutor();

ex.submit(() -> System.out.println("Task"));

ex.shutdown();
```

Platform threads are generally associated
with OS threads.

Virtual threads are suitable for large numbers
of concurrent blocking I/O tasks.

They do not automatically prevent race conditions
or improve CPU-bound performance.

---

# 32. Date and Time API

```java
import java.time.*;
import java.time.format.DateTimeFormatter;
```

```java
LocalDate.now();
LocalTime.now();
LocalDateTime.now();
Instant.now();
```

Formatted timestamp:

```java
DateTimeFormatter f =
    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

String time = LocalDateTime.now().format(f);
```

Symbols:

dd: Day
MM: Month
yyyy: Year
HH: Hour
mm: Minute
ss: Second

LocalDateTime has no time-zone information.
Instant represents a point on the global timeline.

---

# 33. Formatted Output

```java
System.out.printf("%s %d %.2f%n",
                  name, age, salary);
```

| Symbol | Meaning |
|---|---|
| %d | Integer |
| %s | String |
| %f | Floating point |
| %.2f | Two decimal places |
| %c | Character |
| %b | Boolean |
| %n | New line |
| %-15s | Left-aligned String |
| %10s | Right-aligned String |

String.format() returns a formatted String.

printf() prints formatted output.

## toString()

Every class inherits toString() from Object.

```java
@Override
public String toString() {
    return name + " " + marks;
}
```

Automatically used when printing an object.

## Important Object Methods

- toString(): String representation.
- equals(): Object equality.
- hashCode(): Hash value used by hash-based collections.
- getClass(): Runtime class information.

Objects considered equal by equals() must
have equal hashCode() values.

---

# 34. Time Complexity Reference

| Operation | Complexity |
|---|---|
| Array index access | O(1) |
| Array traversal | O(n) |
| 2D array traversal | O(n*m) |
| Linear search | O(n) |
| Binary search on sorted array | O(log n) |
| Bubble sort | O(n^2) |
| Object comparison sorting | O(n log n) worst case |
| ArrayList index access | O(1) |
| ArrayList append | O(1) amortized |
| ArrayList search | O(n) |
| ArrayList middle deletion | O(n) |
| LinkedList index access | O(n) |
| HashMap lookup | O(1) expected |
| HashSet lookup | O(1) expected |
| TreeMap lookup | O(log n) |
| PriorityQueue insertion/removal | O(log n) |
| PriorityQueue peek | O(1) |
| Stream filtering | O(n) |
| Find maximum | O(n) |

---

# 35. Important Java Versions

| Version | Major Features Relevant to Lab |
|---|---|
| Java 5 | Generics, Enhanced For, Executor Framework |
| Java 7 | Try-with-resources, Diamond Operator |
| Java 8 | Lambda, Streams, Date-Time API |
| Java 9 | Private Interface Methods |
| Java 10 | Local Variable Type Inference (var) |
| Java 16 | Records standardized |
| Java 17 | Sealed Classes standardized |
| Java 21 | Virtual Threads standardized |

Most laboratory assignments work with Java 8+.

Virtual thread APIs require Java 21+.

---

# 36. Common Java Exceptions

| Exception | Cause |
|---|---|
| NullPointerException | Accessing null reference |
| ArithmeticException | Integer division by zero |
| ArrayIndexOutOfBoundsException | Invalid array index |
| IndexOutOfBoundsException | Invalid collection index |
| InputMismatchException | Incorrect Scanner input |
| NumberFormatException | Invalid numeric String |
| IOException | Input/output failure |
| FileNotFoundException | File cannot be opened |
| ClassCastException | Invalid object casting |
| ConcurrentModificationException | Unsupported modification during iteration |
| InterruptedException | Thread interrupted while waiting |
| IllegalThreadStateException | Invalid thread lifecycle operation |
| RejectedExecutionException | Executor rejects submitted task |

---

# 37. Important Syntax Differences

Array length:
arr.length

String length:
str.length()

Collection size:
list.size()

Map size:
map.size()

String equality:
a.equals(b)

Primitive equality:
a == b

Create object:
Student s = new Student();

Create array:
int[] arr = new int[10];

Create dynamic list:
List<Integer> list = new ArrayList<>();

Create Map:
Map<String, Integer> map = new HashMap<>();

Inherit class:
class B extends A

Implement interface:
class B implements A

Custom exception:
class InvalidException extends Exception

Create thread:
Thread t = new Thread(() -> task());

Protect shared resource:
synchronized void method() {}

---

# 38. High-Priority Viva Questions

Q. Why is Java platform-independent?
A. Bytecode runs on compatible JVMs across platforms.

Q. What are the four pillars of OOP?
A. Encapsulation, abstraction, inheritance, polymorphism.

Q. Why is main() static?
A. It can be invoked without creating a main-class object.

Q. Can constructors be overridden?
A. No. Constructors are not inherited.

Q. Can constructors be overloaded?
A. Yes.

Q. Difference between this and super?
A. this refers to current object; super accesses parent.

Q. Can an abstract class have a constructor?
A. Yes.

Q. Can an interface have a constructor?
A. No.

Q. Can a class implement multiple interfaces?
A. Yes.

Q. Difference between overloading and overriding?
A. Different parameter lists vs subclass implementation.

Q. What is runtime polymorphism?
A. Overridden method selection based on actual object type.

Q. Why are Strings immutable?
A. Their contents cannot change after creation, supporting
   safe sharing and stable hashing.

Q. Difference between == and equals()?
A. Reference identity vs object-defined equality.

Q. Difference between checked and unchecked exceptions?
A. Checked exceptions must be handled or declared.

Q. Difference between throw and throws?
A. Explicitly throws vs declares possible exceptions.

Q. What is try-with-resources?
A. Automatic closing of AutoCloseable resources.

Q. Difference between ArrayList and LinkedList?
A. Dynamic array vs linked nodes.

Q. Difference between List and Set?
A. List allows duplicates; Set prevents duplicates.

Q. Difference between HashMap and TreeMap?
A. Hash-based lookup vs sorted keys.

Q. What are generics?
A. Compile-time type safety and reusable typed code.

Q. What is Comparator?
A. Defines custom object ordering.

Q. Difference between Comparable and Comparator?
A. Natural ordering vs custom ordering.

Q. What is a lambda expression?
A. Concise implementation of a functional interface.

Q. What is Stream API?
A. API for processing sequences of elements.

Q. Difference between map() and filter()?
A. Transformation vs selection.

Q. What is groupingBy()?
A. Groups elements according to a classifier.

Q. Difference between intermediate and terminal operations?
A. Intermediate returns Stream; terminal consumes Stream.

Q. Can a Stream be reused?
A. No, after a terminal operation.

Q. What is a race condition?
A. Behavior depends on unpredictable concurrent ordering.

Q. Difference between start() and run()?
A. New thread execution vs normal method invocation.

Q. What is join()?
A. Waits for a thread to terminate.

Q. What is synchronization?
A. Coordinates shared-resource access between threads.

Q. Is balance++ atomic?
A. No.

Q. Does volatile make increment atomic?
A. No.

Q. What is deadlock?
A. Threads indefinitely waiting for each other's resources.

Q. Difference between sleep() and wait()?
A. sleep retains monitor locks; wait releases its monitor.

Q. What is ExecutorService?
A. API for managing concurrent tasks and worker threads.

Q. Difference between Runnable and Callable?
A. No result vs returned result.

Q. What is Future?
A. Represents the completion/result of an asynchronous task.

Q. What is a virtual thread?
A. Lightweight JVM-managed thread standardized in Java 21.

Q. Are concurrent collections enough to prevent every race?
A. No. Compound operations may need extra coordination.

---

# 39. Common Practical Examination Mistakes

- Public class name does not match filename.
- Missing semicolon or closing bracket.
- Forgetting required imports.
- Using array index <= length instead of < length.
- Performing integer division instead of floating-point.
- Forgetting to initialize objects in object arrays.
- Comparing Strings using ==.
- Forgetting break in traditional switch.
- Writing a return type for a constructor.
- Forgetting public when implementing interface methods.
- Confusing extends with implements.
- Using list.length instead of list.size().
- Using primitives directly in generics.
- Accessing absent HashMap values without null checks.
- Structurally modifying ArrayList during for-each traversal.
- Forgetting Stream terminal operations.
- Reusing a consumed Stream.
- Forgetting append mode during file writing.
- Confusing EOF values null and -1.
- Calling run() instead of start().
- Forgetting join() before reading final results.
- Assuming synchronized protects unrelated objects.
- Forgetting executor.shutdown().
- Ignoring awaitTermination() timeout.
- Using Java 21 APIs on Java 8 or 17.

---

# 40. Final Revision Checklist

## Fundamentals
- [ ] JDK, JRE, JVM
- [ ] Primitive and reference data types
- [ ] Scanner and input validation
- [ ] Loops and conditionals
- [ ] Arrays and 2D arrays
- [ ] String methods and StringBuilder
- [ ] Type casting

## OOP
- [ ] Classes and objects
- [ ] Constructors
- [ ] this and super
- [ ] static and final
- [ ] Access modifiers
- [ ] Encapsulation
- [ ] Inheritance
- [ ] Abstraction
- [ ] Interface vs abstract class
- [ ] Overloading vs overriding
- [ ] Runtime polymorphism

## Exception and File Handling
- [ ] Checked vs unchecked exceptions
- [ ] throw vs throws
- [ ] Custom exceptions
- [ ] try-catch-finally
- [ ] FileReader and FileWriter
- [ ] BufferedReader
- [ ] Try-with-resources

## Collections and Streams
- [ ] ArrayList and LinkedList
- [ ] HashMap and HashSet
- [ ] Queue and PriorityQueue
- [ ] Generics and wrapper classes
- [ ] Iterator
- [ ] Comparator vs Comparable
- [ ] Lambda expressions
- [ ] Functional interfaces
- [ ] Stream pipeline
- [ ] filter(), map(), collect()
- [ ] groupingBy(), counting(), averagingDouble()

## Multithreading and Concurrency
- [ ] Process vs thread
- [ ] Thread lifecycle
- [ ] Runnable and Thread
- [ ] start(), run(), join()
- [ ] Synchronization
- [ ] Critical section and race condition
- [ ] Atomicity and visibility
- [ ] Deadlock, starvation and livelock
- [ ] ExecutorService
- [ ] Callable and Future
- [ ] Concurrent collections
- [ ] Virtual threads

---

# 41. Compilation and Execution

All assignments are designed as standalone Java
programs without external libraries.

Check installation:

```
java -version
javac -version
```

Compile individual assignment:

```
javac ass1.java
```

Run:

```
java ass1
```

Replace ass1 with the corresponding assignment
number from ass1 to ass10.

Ensure the filename matches the public class name.

---

# Recommended Study Order

1. Arrays, loops and Strings
2. Classes, objects and constructors
3. Complete OOP concepts
4. Exception handling and file handling
5. Collections and Generics
6. Lambda expressions and Streams
7. Multithreading and synchronization
8. ExecutorService and modern concurrency

Focus on understanding how each concept works
rather than memorizing entire programs.

Once the concepts are clear, the assignments
become combinations of familiar Java syntax.
