import java.util.*;

public class ass3 {
    static class Student {
        String name;
        int[] marks;
        Student(String name, int[] marks) {
            this.name = name;
            this.marks = marks;
        }
        int total() {
            int sum = 0;
            for (int x : marks) sum += x;
            return sum;
        }
        double average() { return (double)total()/marks.length; }
        String grade() {
            double a = average();
            if (a >= 90) return "A+";
            if (a >= 75) return "A";
            if (a >= 60) return "B";
            if (a >= 40) return "C";
            return "F";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students and subjects: ");
        int n = sc.nextInt(), m = sc.nextInt();
        if (n <= 0 || m <= 0) return;
        Student[] s = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Name (one word) and " + m + " marks (0-100): ");
            String name = sc.next();
            int[] marks = new int[m];
            for (int j = 0; j < m; j++) {
                marks[j] = sc.nextInt();
                if (marks[j] < 0 || marks[j] > 100) {
                    System.out.print("Re-enter valid mark: "); j--;
                }
            }
            s[i] = new Student(name, marks);
        }
        Arrays.sort(s, Comparator.comparingInt(Student::total).reversed());
        System.out.println("Rank Name Total Average Grade");
        for (int i = 0; i < n; i++)
            System.out.printf("%d %s %d %.2f %s%n", i+1, s[i].name, s[i].total(), s[i].average(), s[i].grade());
    }
}

/*
ASSIGNMENT 3 - STUDENT GRADE MANAGEMENT
Run: javac ass3.java && java ass3
1. Student is a class containing name and marks. Each object stores one student.
2. The constructor initializes fields; this.name means the current object's field.
3. total(), average() and grade() implement the calculations inside the class.
4. Student[] stores multiple objects. Arrays.sort orders them by descending total.
5. Student::total is a method reference; comparingInt makes a comparator.
6. Grade is based on average only (example grading scale); equal totals retain input order.
Try: 3 2, then Ana 80 90, Ben 90 95, Sam 40 50.
*/







































































































































































































































































































/*
====================================================
     ASSIGNMENT 3 - STUDENT GRADE MANAGEMENT
====================================================

AIM:
Implement a Student class using object-oriented
programming to:
1. Store student details and multiple subject marks.
2. Calculate total, average and grade.
3. Accept details of multiple students.
4. Display students ranked by performance.

================== 1. OOP CONCEPTS =================

OOP stands for Object-Oriented Programming.
It organizes programs around classes and objects.

Four pillars of OOP:

1. Encapsulation:
   Combining data and methods within a class and
   controlling access to the data.

2. Abstraction:
   Hiding implementation details and exposing
   only necessary functionality.

3. Inheritance:
   Acquiring properties and methods of another class.

4. Polymorphism:
   Performing operations in different forms, such as
   method overloading and method overriding.

This assignment primarily demonstrates classes,
objects, encapsulation, constructors and methods.

================== 2. CLASS AND OBJECT =============

Class:
A blueprint that defines properties and behavior.

Object:
An instance of a class.

Syntax:

class Student {
    String name;
    int roll;
    int[] marks;
    double avg;
    int total;
    char grade;
}

Creating an object:

Student s = new Student();

Student -> Class/data type
s       -> Reference variable
new     -> Creates an object
Student() -> Constructor

Accessing members:

s.name = "Yash";
s.roll = 1;

Every Student object has its own instance variables.

Student s1 = new Student();
Student s2 = new Student();

Changing s1.name does not change s2.name.

================== 3. CONSTRUCTORS =================

A constructor initializes an object when created.

Properties:
- Same name as the class.
- Has no return type, not even void.
- Automatically invoked during object creation.
- Can be overloaded.

No-argument constructor:

Student() {
    name = "Unknown";
    total = 0;
}

Parameterized constructor:

Student(String name, int roll, int m) {
    this.name = name;
    this.roll = roll;
    this.marks = new int[m];
}

Creating an object:

Student s = new Student("Yash", 1, 3);

The marks array now stores marks of 3 subjects.

Default constructor:
Java provides a no-argument default constructor
only when no constructor is explicitly declared.

Constructor overloading:
Multiple constructors with different parameters.

================== 4. THIS KEYWORD =================

this refers to the current object.

Student(String name) {
    this.name = name;
}

this.name -> Instance variable
name      -> Constructor parameter

Without this:

name = name;

Only the local parameter is assigned to itself.

this can also be used to access current object's
methods and other constructors.

================== 5. ACCESS MODIFIERS =============

public:
Accessible from other classes.

private:
Accessible within the declaring class.

protected:
Accessible within the same package and, subject
to Java's rules, subclasses outside the package.

default (no modifier):
Accessible within the same package.

Example of encapsulation:

class Student {
    private int roll;

    public void setRoll(int r) {
        roll = r;
    }

    public int getRoll() {
        return roll;
    }
}

Setter modifies data.
Getter retrieves data.

Encapsulation helps protect data and allows
validation before modifying it.

================== 6. METHODS ======================

A method is a reusable block of code that
performs a specific task.

Syntax:

returnType methodName(parameters) {
    statements;
}

Method without return value:

void display() {
    System.out.println(name);
}

Method returning a value:

int getTotal() {
    return total;
}

Method with parameters:

void setName(String n) {
    name = n;
}

Calling methods:

s.display();
int t = s.getTotal();
s.setName("Yash");

Difference between method and constructor:

Constructor:
Initializes an object, no return type,
same name as class.

Method:
Performs an operation, may return a value,
called explicitly.

================== 7. STATIC VS NON-STATIC =========

Instance variable:
Each object has its own copy.

int total;

Static variable:
Shared among all objects of the class.

static int count = 0;

Instance method:

void calculate() {
    // Access current student's marks
}

Static method:

static void message() {
    System.out.println("Hello");
}

Static methods belong to the class.
Instance methods operate on particular objects.

main() is static because it can be called
without creating an instance of the main class.

================== 8. ARRAY OF OBJECTS =============

Student[] students = new Student[3];

Creates an array of 3 Student references.

Initially:

students[0] = null;
students[1] = null;
students[2] = null;

It does NOT create three Student objects.

Objects must be created individually:

for(int i = 0; i < 3; i++) {
    students[i] = new Student();
}

Accessing object properties:

students[0].name = "Yash";

Calling an object's method:

students[0].calculate();

Accessing a method through a null reference
causes NullPointerException.

Difference:

int[] arr = new int[3];
Stores primitive integers initialized to 0.

Student[] arr = new Student[3];
Stores references initialized to null.

================== 9. ACCEPTING STUDENT DETAILS =====

import java.util.Scanner;

Example method inside Student class:

void input(Scanner sc, int m) {
    name = sc.next();
    roll = sc.nextInt();
    marks = new int[m];

    for(int i = 0; i < m; i++) {
        marks[i] = sc.nextInt();
    }
}

Inside main:

Student[] students = new Student[n];

for(int i = 0; i < n; i++) {
    students[i] = new Student();
    students[i].input(sc, m);
}

Passing Scanner as a parameter allows all objects
to reuse the same Scanner.

next() reads one token.
nextLine() reads an entire line.

Validate marks between 0 and 100.
Validate student and subject counts as positive.

================== 10. CALCULATING RESULTS ==========

Method inside Student class:

void calculate() {
    total = 0;

    for(int x : marks) {
        total += x;
    }

    avg = (double) total / marks.length;

    if(avg >= 90)
        grade = 'A';
    else if(avg >= 75)
        grade = 'B';
    else if(avg >= 60)
        grade = 'C';
    else if(avg >= 40)
        grade = 'D';
    else
        grade = 'F';
}

Enhanced for loop:

for(int x : marks)

Visits every element of marks[].

total = 0 resets the result before recalculation.
Otherwise calling calculate() twice would
incorrectly accumulate marks again.

Type casting:

(double) total / marks.length

Avoids integer division.

85 / 2          = 42
(double) 85 / 2 = 42.5

Grade conditions are checked from highest
to lowest.

These grade thresholds are examples.

================== 11. RANKING STUDENTS =============

Ranking requires sorting students according
to total marks or average marks.

Descending order:
Highest marks first.

Ascending order:
Lowest marks first.

When all students have the same subject count,
sorting by total and average gives the same order.

Simple Bubble Sort:

for(int i = 0; i < n-1; i++) {
    for(int j = 0; j < n-i-1; j++) {

        if(students[j].total < students[j+1].total) {

            Student temp = students[j];
            students[j] = students[j+1];
            students[j+1] = temp;
        }
    }
}

Working:
Compare adjacent students and swap them if
the left student has a smaller total.

IMPORTANT:
We swap entire Student references, not only marks.

This preserves name, roll number, marks,
average and grade together.

Student temp = students[j];

temp is a temporary reference, not a new object.

Bubble Sort time complexity: O(n*n)
Auxiliary space complexity: O(1)

================== 12. BUILT-IN SORTING =============

Alternative using Arrays and Comparator:

import java.util.Arrays;

Arrays.sort(students,
    (a, b) -> Integer.compare(b.total, a.total));

Here:
a and b represent two Student objects.
-> represents a lambda expression.

Integer.compare(x, y) returns:
Negative if x < y.
Zero if x == y.
Positive if x > y.

Comparing b.total before a.total produces
descending order.

For ascending order:

Arrays.sort(students,
    (a, b) -> Integer.compare(a.total, b.total));

Sorting by average:

Arrays.sort(students,
    (a, b) -> Double.compare(b.avg, a.avg));

Bubble Sort is easier to explain in basic
practical exams. Arrays.sort is more concise
and efficient for larger datasets.

================== 13. DISPLAY METHOD ==============

Inside Student class:

void display() {
    System.out.printf("%d %s %d %.2f %c%n",
                      roll, name, total, avg, grade);
}

Inside main, after sorting:

for(int i = 0; i < n; i++) {
    System.out.print("Rank " + (i+1) + ": ");
    students[i].display();
}

Format specifiers:

%d   -> Integer
%s   -> String
%f   -> Floating-point value
%.2f -> Two decimal places
%c   -> Character
%n   -> New line

Rank = i+1 because array indexing starts from 0.

This simple ranking assigns consecutive positions.
Students with equal marks receive different
positions, unless shared-rank logic is added.

================== 14. DRY RUN =====================

Input:

Student   Marks       Total   Average   Grade
Yash      80 90 85     255     85.00      B
Amit      90 95 85     270     90.00      A
Rahul     60 70 80     210     70.00      C

Before sorting:

students[0] -> Yash  (255)
students[1] -> Amit  (270)
students[2] -> Rahul (210)

Compare Yash and Amit:
255 < 270, therefore swap.

After sorting:

students[0] -> Amit  (270)
students[1] -> Yash  (255)
students[2] -> Rahul (210)

Final output:

Rank  Name     Total   Average   Grade
1     Amit      270     90.00      A
2     Yash      255     85.00      B
3     Rahul     210     70.00      C

================== 15. PROGRAM STRUCTURE ============

class Student {
    // Instance variables
    // Constructor (optional)
    // input() method
    // calculate() method
    // display() method
}

public class ass3 {
    public static void main(String[] args) {
        // Create Scanner
        // Accept student and subject counts
        // Create array of Student objects
        // Accept each student's details
        // Calculate results
        // Sort students
        // Display ranked list
        // Close Scanner
    }
}

Multiple classes can exist in one Java file.

Only one top-level class can be public in
this single-file implementation.

The filename must match the public class:

ass3.java

================== 16. ALGORITHM ===================

1. Define Student class with required variables.
2. Define input, calculate and display methods.
3. Accept number of students and subjects.
4. Create an array of Student references.
5. Create each Student object.
6. Accept student details and marks.
7. Calculate total, average and grade.
8. Sort Student references in descending order.
9. Display ranked student records.
10. Stop.

================== 17. MEMORY CONCEPTS ==============

Objects and arrays are generally allocated
on the JVM heap.

Local reference variables conceptually belong
to method stack frames.

Example:

Student s = new Student();

s refers to a Student object.

Student t = s;

Both s and t refer to the same object.

Changing t.name also changes the name seen
through s because the object is shared.

Garbage Collection:
Java automatically reclaims memory occupied
by objects that are no longer reachable.

================== 18. COMPLEXITY ==================

n = Number of students
m = Number of subjects

Accepting marks:       O(n*m)
Calculating results:   O(n*m)
Bubble Sort:           O(n*n)
Built-in object sort:  O(n log n) worst case
Displaying results:   O(n)

Overall with Bubble Sort:
Time:  O(n*m + n*n)
Space: O(n*m)

================== 19. VIVA QUESTIONS ==============

Q. What is a class?
A blueprint defining data and behavior.

Q. What is an object?
An instance of a class.

Q. What are the four pillars of OOP?
Encapsulation, abstraction, inheritance,
and polymorphism.

Q. What is encapsulation?
Combining data and methods and controlling
access to internal data.

Q. What is a constructor?
A special class member used to initialize objects.

Q. Can constructors have a return type?
No, not even void.

Q. Can constructors be overloaded?
Yes, using different parameter lists.

Q. Can constructors be overridden?
No. Constructors are not inherited.

Q. What is this?
A reference to the current object.

Q. What is new?
A keyword used to create objects and arrays.

Q. What is null?
A reference value that refers to no object.

Q. What is an instance variable?
A variable belonging to an individual object.

Q. What is a static variable?
A class-level variable shared by its instances.

Q. What is method overloading?
Same method name with different parameter lists.

Q. What is method overriding?
A subclass provides its own implementation
of an inherited instance method.

Q. What is an array of objects?
An array storing references to objects.

Q. Does new Student[5] create five objects?
No. It creates five initially null references.

Q. Why use a Student class?
It keeps all related data and methods together.

Q. Why swap objects instead of totals?
To preserve the association between student
details and their marks.

Q. Why use Bubble Sort?
It is simple and demonstrates nested loops,
comparisons and swapping.

Q. What is a lambda expression?
A concise way to provide an implementation
of a functional interface.

Q. What is a Comparator?
An interface that defines a custom ordering
between objects.

Q. Why use double for average?
To preserve decimal values.

Q. What is garbage collection?
Automatic reclamation of unreachable objects.

Q. Difference between Assignment 2 and 3?

Assignment 2:
Parallel arrays and procedural logic.

Assignment 3:
Student class, objects, methods, constructors
and ranking using an array of objects.

================== 20. COMMON MISTAKES =============

1. Forgetting to initialize each Student object.
2. Writing void before a constructor.
3. Forgetting this when parameter names conflict.
4. Not resetting total before calculation.
5. Performing integer division for average.
6. Swapping only marks instead of objects.
7. Using the wrong sorting comparison operator.
8. Declaring student marks as static.
9. Accessing private variables directly from
   another class instead of using getters.
10. Forgetting to allocate the marks array.

Compilation:
javac ass3.java

Execution:
java ass3

No external dependencies required.

====================================================
                 END OF ASSIGNMENT 3
====================================================
*/
