import java.util.Scanner;

public class ass2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students and subjects: ");
        int n = sc.nextInt(), m = sc.nextInt();
        if (n <= 0 || m <= 0) return;
        String[] names = new String[n];
        int[][] marks = new int[n][m];
        for (int i = 0; i < n; i++) {
            System.out.print("Student name (one word): ");
            names[i] = sc.next();
            for (int j = 0; j < m; j++) {
                do {
                    System.out.print("Subject " + (j+1) + " marks (0-100): ");
                    marks[i][j] = sc.nextInt();
                } while (marks[i][j] < 0 || marks[i][j] > 100);
            }
        }
        int best = -1;
        String topper = "";
        for (int i = 0; i < n; i++) {
            int total = 0;
            boolean pass = true;
            for (int x : marks[i]) {
                total += x;
                if (x < 40) pass = false;
            }
            System.out.printf("%s Total=%d Average=%.2f %s%n", names[i], total, (double)total/m, pass ? "Pass" : "Fail");
            if (total > best) { best = total; topper = names[i]; }
        }
        for (int j = 0; j < m; j++) {
            int sum = 0, high = 0, low = 100;
            for (int i = 0; i < n; i++) {
                int x = marks[i][j];
                sum += x;
                if (x > high) high = x;
                if (x < low) low = x;
            }
            System.out.printf("Subject %d: Avg=%.2f High=%d Low=%d%n", j+1, (double)sum/n, high, low);
        }
        System.out.println("Topper: " + topper);
    }
}

/*
ASSIGNMENT 2 - STUDENT MARKS ANALYZER
Run: javac ass2.java && java ass2
1. names[i] identifies a student; marks[i][j] stores their subject j marks.
2. Nested loops accept every student's marks and validate the 0-100 range.
3. A row-wise loop calculates total, average and pass/fail (40 per subject).
4. Column-wise loops calculate each subject's average, maximum and minimum.
5. (double) prevents integer division; ?: is the ternary conditional operator.
6. Topper means highest total; ties keep the first student.
Try: 2 3, then Ana 80 90 70, then Ben 50 35 60.
*/

































































































































































































































































































/*
====================================================
     ASSIGNMENT 2 - STUDENT MARKS ANALYZER
====================================================

AIM:
Manage and analyze student marks across multiple
subjects using arrays, loops and conditionals.

==================== 1. ARRAYS ====================

An array stores multiple values of the same data
type and has a fixed size.

1D Array:
int[] marks = new int[5];
int[] marks = {80, 90, 75, 85, 60};

Access: marks[0]
Update: marks[0] = 95;
Length: marks.length

2D Array:
int[][] marks = new int[3][4];

3 rows represent students.
4 columns represent subjects.

             Sub1  Sub2  Sub3  Sub4
Student 1     80    90    75    85
Student 2     60    70    80    90
Student 3     95    85    90    80

marks[0][1] = 90;

First index represents student.
Second index represents subject.

marks.length     -> Number of rows
marks[0].length  -> Number of columns

Default value of int array elements is 0.
Array indexing starts from 0.

==================== 2. SCANNER ===================

import java.util.Scanner;
Scanner sc = new Scanner(System.in);

int n = sc.nextInt();
double x = sc.nextDouble();
String name = sc.next();
String fullName = sc.nextLine();

next() reads a single token.
nextLine() reads an entire line.

After nextInt(), use sc.nextLine() if necessary
to consume the remaining newline.

================== 3. NESTED LOOPS ================

A loop inside another loop is called a nested loop.

for(int i = 0; i < n; i++) {
    for(int j = 0; j < m; j++) {
        marks[i][j] = sc.nextInt();
    }
}

n = number of students
m = number of subjects

Outer loop traverses students.
Inner loop traverses subjects of each student.

For 3 students and 4 subjects, the inner loop
body executes a total of 3 * 4 = 12 times.

Time complexity: O(n*m)

================== 4. DATA STORAGE ================

int n = sc.nextInt();
int m = sc.nextInt();

String[] names = new String[n];
int[][] marks = new int[n][m];
int[] totals = new int[n];
double[] avg = new double[n];

Parallel arrays:
The same index represents the same student
across different arrays.

names[0]  -> First student's name
marks[0]  -> First student's subject marks
totals[0] -> First student's total
avg[0]    -> First student's average

================== 5. ACCEPTING MARKS =============

for(int i = 0; i < n; i++) {
    names[i] = sc.next();

    for(int j = 0; j < m; j++) {
        marks[i][j] = sc.nextInt();
    }
}

Input validation:

if(mark >= 0 && mark <= 100)
    marks[i][j] = mark;
else
    System.out.println("Invalid marks");

Validate n and m as positive numbers before
creating arrays or calculating averages.

================== 6. TOTAL AND AVERAGE ===========

for(int i = 0; i < n; i++) {
    int sum = 0;

    for(int j = 0; j < m; j++) {
        sum += marks[i][j];
    }

    totals[i] = sum;
    avg[i] = (double) sum / m;
}

IMPORTANT:
sum is initialized inside the outer loop so
that it resets for every student.

+= adds to the existing value.

Type casting:
(double) sum / m

Converts sum into double before division.

85 / 2           = 42
(double) 85 / 2  = 42.5

Integer division discards the fractional part.

================== 7. FINDING TOPPER ==============

int max = 0;

for(int i = 1; i < n; i++) {
    if(totals[i] > totals[max])
        max = i;
}

System.out.println(names[max]);

max stores the INDEX of the highest-scoring student.

For lowest scoring student:

int min = 0;

for(int i = 1; i < n; i++) {
    if(totals[i] < totals[min])
        min = i;
}

No sorting is required.
Time complexity: O(n)

If totals are equal, the first student is retained.

================== 8. SUBJECT-WISE AVERAGE ========

for(int j = 0; j < m; j++) {
    int sum = 0;

    for(int i = 0; i < n; i++) {
        sum += marks[i][j];
    }

    System.out.println((double) sum / n);
}

Notice the reversed loops:

Student-wise analysis:
Outer loop = students
Inner loop = subjects

Subject-wise analysis:
Outer loop = subjects
Inner loop = students

================== 9. GRADING AND PASS/FAIL =======

Example grading criteria:

if(avg[i] >= 90)
    grade = 'A';
else if(avg[i] >= 75)
    grade = 'B';
else if(avg[i] >= 60)
    grade = 'C';
else if(avg[i] >= 40)
    grade = 'D';
else
    grade = 'F';

Declare grade using:
char grade;

Conditions should be checked from highest to lowest.

To check whether a student passed ALL subjects:

boolean pass = true;

for(int j = 0; j < m; j++) {
    if(marks[i][j] < 40) {
        pass = false;
        break;
    }
}

A student may have a passing average but still
fail an individual subject.

Grading criteria and passing marks are examples.

================== 10. DISPLAYING RESULTS =========

for(int i = 0; i < n; i++) {
    System.out.println(names[i]);
    System.out.println(totals[i]);
    System.out.println(avg[i]);
}

Formatted output:

System.out.printf("%s %d %.2f%n",
                  names[i], totals[i], avg[i]);

%s   -> String
%d   -> Integer
%f   -> Floating-point value
%.2f -> Two decimal places
%c   -> Character
%n   -> New line

================== 11. MENU-DRIVEN SYSTEM =========

int ch;

do {
    System.out.println("1.Add 2.Display 3.Topper 4.Exit");
    ch = sc.nextInt();

    switch(ch) {
        case 1:
            // Accept marks
            break;
        case 2:
            // Display results
            break;
        case 3:
            // Find topper
            break;
        case 4:
            break;
        default:
            System.out.println("Invalid choice");
    }
} while(ch != 4);

A do-while loop executes at least once.

break exits the switch or nearest enclosing loop.
continue skips the current loop iteration.
default handles unmatched choices.

A menu is optional for this assignment.

================== 12. DRY RUN ====================

Input:

Students = 3
Subjects = 3

Name       Marks          Total     Average
Yash       80 90 70        240       80.00
Rahul      60 70 80        210       70.00
Amit       90 95 85        270       90.00

names[]  = {"Yash", "Rahul", "Amit"}
totals[] = {240, 210, 270}
avg[]    = {80.0, 70.0, 90.0}

Highest scoring student = Amit
Lowest scoring student  = Rahul

Subject 1 average = (80+60+90)/3 = 76.67
Subject 2 average = (90+70+95)/3 = 85.00
Subject 3 average = (70+80+85)/3 = 78.33

================== 13. ALGORITHM ==================

1. Accept number of students and subjects.
2. Initialize required arrays.
3. Accept student names and subject marks.
4. Validate marks using conditionals.
5. Calculate total using nested loops.
6. Calculate average using type casting.
7. Determine grades using if-else.
8. Find highest and lowest scoring students.
9. Display results.
10. Close Scanner.

================== 14. COMPLEXITY =================

n = number of students
m = number of subjects

Accepting marks:       O(n*m)
Calculating totals:    O(n*m)
Calculating averages:  O(n)
Finding topper:        O(n)
Subject-wise average:  O(n*m)

Overall time complexity:  O(n*m)
Overall space complexity: O(n*m)

================== 15. VIVA QUESTIONS ==============

Q. What is a 2D array?
An array of arrays accessed using two indexes.

Q. Why use a 2D array here?
To store multiple subject marks for each student.

Q. Why use nested loops?
To traverse every student and every subject.

Q. Why initialize sum inside the outer loop?
To reset the total for each student.

Q. What is type casting?
Converting a value from one data type to another.

Q. Why cast sum to double?
To avoid integer division while finding average.

Q. Difference between =, == and +=?
= assigns, == compares, += accumulates.

Q. What is an enhanced for loop?
A loop that directly traverses array elements.

for(int x : marks[0])
    System.out.println(x);

Q. Difference between array and ArrayList?
Array is fixed-size; ArrayList is dynamically sized.

Q. What is ArrayIndexOutOfBoundsException?
Exception caused by accessing an invalid array index.

Q. What is ArithmeticException?
An exception caused by operations such as
integer division by zero.

Q. What is InputMismatchException?
Occurs when Scanner receives an incompatible
input type, such as text instead of an integer.

Q. What is the difference between length and size?
Array      -> arr.length
String     -> str.length()
Collection -> list.size()

Q. Can Java arrays have unequal row lengths?
Yes. They are called jagged arrays.

int[][] arr = {{1,2}, {3,4,5}};

Q. Is sorting necessary to find the topper?
No. Linear traversal is sufficient.

Q. Difference between Assignment 2 and 3?
Assignment 2 uses arrays and procedural logic.
Assignment 3 introduces Student objects, methods,
encapsulation and ranking based on performance.

================== 16. COMMON MISTAKES ============

1. Using <= instead of < in array traversal.
2. Forgetting to reset sum for each student.
3. Performing integer division for averages.
4. Interchanging row and column indexes.
5. Dividing by students instead of subjects
   while calculating an individual average.
6. Accepting marks outside the range 0-100.
7. Confusing maximum index with maximum value.
8. Using nextLine() immediately after nextInt()
   without handling the remaining newline.

================== 17. LIMITATIONS =================

Arrays have a fixed size.
Records are not permanently stored.
Input exceptions require additional handling.
A Student class would provide better organization.

Compilation:
javac ass2.java

Execution:
java ass2

No external dependencies are required.

====================================================
                 END OF ASSIGNMENT 2
====================================================
*/
