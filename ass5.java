
import java.util.*;
import java.io.*;

public class ass5 {

    static class InvalidAgeException extends Exception {
        InvalidAgeException(String msg) {
            super(msg);
        }
    }

    static void validate(int age) throws InvalidAgeException {
        if(age <= 0 || age > 120)
            throw new InvalidAgeException("Invalid age");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("1.Add 2.Display 3.Exit");
            ch = sc.nextInt();

            try {
                switch(ch) {

                    case 1:
                        System.out.println("Enter ID, Name, Age:");
                        int id = sc.nextInt();
                        String name = sc.next();
                        int age = sc.nextInt();

                        validate(age);

                        try(FileWriter fw = new FileWriter("patients.txt", true)) {
                            fw.write(id + "," + name + "," + age + "\n");
                        }

                        System.out.println("Patient saved");
                        break;

                    case 2:
                        try(BufferedReader br = new BufferedReader(
                                new FileReader("patients.txt"))) {

                            String line;

                            while((line = br.readLine()) != null) {
                                System.out.println(line);
                            }
                        }
                        break;

                    case 3:
                        break;

                    default:
                        System.out.println("Invalid choice");
                }
            }
            catch(InvalidAgeException e) {
                System.out.println(e.getMessage());
            }
            catch(IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
            catch(InputMismatchException e) {
                System.out.println("Invalid input");
                sc.nextLine();
            }

        } while(ch != 3);

        sc.close();
    }
}



































































































































































































































































































































/*
====================================================
   ASSIGNMENT 5 - HOSPITAL PATIENT RECORD MANAGER
====================================================

AIM:
Manage patient records using exception handling,
custom exceptions, file handling and
try-with-resources.

================== 1. EXCEPTION HANDLING ===========

An exception is an event occurring during program
execution that interrupts its normal flow.

Examples:
- Division by zero
- Invalid array index
- File not found
- Incorrect input type
- Invalid patient age

Exception handling allows a program to respond
to errors instead of terminating unexpectedly.

Exception handling keywords:

try     -> Contains potentially risky code.
catch   -> Handles an exception.
finally -> Usually executes regardless of exception.
throw   -> Explicitly throws an exception.
throws  -> Declares possible method exceptions.

Basic syntax:

try {
    int a = 10 / 0;
}
catch(ArithmeticException e) {
    System.out.println("Cannot divide by zero");
}
finally {
    System.out.println("Completed");
}

If an exception occurs, the remaining statements
in the try block are skipped and control moves
to a matching catch block.

================== 2. EXCEPTION HIERARCHY ==========

                 Object
                    |
                Throwable
               /         \
            Error      Exception
                       /       \
              IOException    RuntimeException
                               |
                       ArithmeticException
                       NullPointerException
                       InputMismatchException

Error:
Serious problems generally not intended to be
handled by normal application code.

Examples:
OutOfMemoryError
StackOverflowError

Exception:
Problems that applications may handle.

================== 3. CHECKED VS UNCHECKED =========

CHECKED EXCEPTIONS:

Compiler requires them to be handled or declared
using throws.

Examples:
IOException
FileNotFoundException
SQLException

UNCHECKED EXCEPTIONS:

Compiler does not require explicit handling.

Examples:
ArithmeticException
NullPointerException
ArrayIndexOutOfBoundsException
InputMismatchException

RuntimeException and its subclasses are unchecked.

Both checked and unchecked exceptions can occur
during program execution.

================== 4. COMMON EXCEPTIONS ============

ArithmeticException:
Integer division by zero.

NullPointerException:
Accessing members through a null reference.

ArrayIndexOutOfBoundsException:
Accessing an invalid array index.

InputMismatchException:
Entering incompatible input into Scanner.

IOException:
Failure during input/output operations.

FileNotFoundException:
Requested file cannot be opened.

NumberFormatException:
Converting an invalid String into a number.

Example:
Integer.parseInt("abc");

================== 5. CUSTOM EXCEPTIONS ============

A custom exception is a user-defined exception
created for application-specific problems.

Syntax:

class InvalidAgeException extends Exception {

    InvalidAgeException(String msg) {
        super(msg);
    }
}

Explanation:

extends Exception:
Creates a custom checked exception.

InvalidAgeException(String msg):
Parameterized constructor accepting error message.

super(msg):
Calls the parent Exception constructor and
stores the error message.

Creating an exception:

new InvalidAgeException("Invalid age");

Throwing an exception:

throw new InvalidAgeException("Invalid age");

Retrieving its message:

e.getMessage();

Custom unchecked exceptions can be created
by extending RuntimeException instead.

================== 6. THROW VS THROWS ==============

throw:
Used to explicitly throw an exception object.

Example:

throw new InvalidAgeException("Invalid age");

throws:
Used in a method declaration to indicate
exceptions that may propagate to its caller.

Example:

static void validate(int age)
        throws InvalidAgeException {

    if(age <= 0 || age > 120)
        throw new InvalidAgeException("Invalid age");
}

Working:

validate(21);
No exception. Method completes normally.

validate(-5);
Throws InvalidAgeException.

The caller must handle or declare this checked
exception.

throw  -> Performs the throwing operation.
throws -> Declares possible exceptions.

================== 7. TRY, CATCH, FINALLY ==========

try {
    validate(age);
}
catch(InvalidAgeException e) {
    System.out.println(e.getMessage());
}

e is a reference to the exception object.

Multiple catch blocks:

try {
    // Risky operations
}
catch(FileNotFoundException e) {
    System.out.println("File missing");
}
catch(IOException e) {
    System.out.println("File error");
}
catch(Exception e) {
    System.out.println("Other error");
}

More specific exception types must appear
before their parent exception types.

Multi-catch syntax:

catch(IOException | InputMismatchException e) {
    System.out.println(e.getMessage());
}

finally:

finally {
    System.out.println("Cleanup");
}

Normally used for resource cleanup and operations
that must happen whether an exception occurs or not.

================== 8. EXCEPTION PROPAGATION ========

An exception not handled inside a method can
propagate to its calling method.

Example:

main()
  |
  v
validate(age)
  |
  v
throw InvalidAgeException
  |
  v
catch block inside main()

When validate() throws an exception, the next
file-writing statement is not executed.

This prevents invalid patient records from
being saved.

================== 9. FILE HANDLING ================

File handling allows programs to store and
retrieve data from permanent storage.

Unlike arrays, data saved in a file remains
available after the program terminates.

Import:

import java.io.*;

Important file handling classes:

File:
Represents a file or directory path.

FileWriter:
Writes character/text data to files.

FileReader:
Reads character/text data from files.

BufferedReader:
Efficiently reads character data and supports
reading complete lines.

BufferedWriter:
Efficiently writes character data using buffering.

FileInputStream:
Reads binary bytes.

FileOutputStream:
Writes binary bytes.

================== 10. FILEWRITER ===================

Syntax:

FileWriter fw = new FileWriter("patients.txt");

fw.write("101,Yash,21\n");
fw.close();

By default, FileWriter overwrites existing
file contents.

Append mode:

FileWriter fw = new FileWriter("patients.txt", true);

true  -> Append new data.
false -> Overwrite existing contents.

FileWriter creates the file if it does not
already exist, provided its location is valid
and writable.

Application:

fw.write(id + "," + name + "," + age + "\n");

Example:

id = 101
name = "Yash"
age = 21

Data written:

101,Yash,21

\n represents a new line.

Comma-separated values make records easy
to read and process.

================== 11. FILEREADER ===================

FileReader reads characters from text files.

Syntax:

FileReader fr = new FileReader("patients.txt");

int ch;

while((ch = fr.read()) != -1) {
    System.out.print((char) ch);
}

fr.close();

read() returns a character value as an int.

-1 indicates end of file (EOF).

FileReader reads characters, while
FileInputStream reads raw bytes.

================== 12. BUFFEREDREADER ==============

BufferedReader uses an internal buffer to
improve reading efficiency.

Syntax:

BufferedReader br = new BufferedReader(
                        new FileReader("patients.txt"));

String line;

while((line = br.readLine()) != null) {
    System.out.println(line);
}

br.close();

readLine() reads one complete line without
the line-ending characters.

It returns null when the end of the file
is reached.

Difference:

FileReader.read()          -> Character
BufferedReader.readLine() -> String

EOF:

read()     -> -1
readLine() -> null

================== 13. BUFFEREDWRITER ==============

Alternative for efficiently writing text:

BufferedWriter bw = new BufferedWriter(
                        new FileWriter("patients.txt", true));

bw.write("101,Yash,21");
bw.newLine();
bw.close();

Buffering reduces frequent underlying
input/output operations.

flush():
Forces buffered output to be passed to the
underlying destination.

close():
Closes the resource and flushes pending output
where applicable.

================== 14. TRY-WITH-RESOURCES ===========

Traditional approach:

FileWriter fw = new FileWriter("patients.txt");
fw.write("Hello");
fw.close();

Problem:
If an exception occurs before close(), the
resource might remain open.

Try-with-resources automatically closes
resources when the block finishes, even if
an exception occurs.

Syntax:

try(FileWriter fw = new FileWriter("patients.txt")) {
    fw.write("Hello");
}
catch(IOException e) {
    System.out.println(e.getMessage());
}

Resources are declared inside try parentheses.

The resource must implement AutoCloseable.

Examples:
Scanner
FileWriter
FileReader
BufferedReader
BufferedWriter

Try-with-resources was introduced in Java 7.

Multiple resources:

try(FileReader fr = new FileReader("patients.txt");
    BufferedReader br = new BufferedReader(fr)) {

    System.out.println(br.readLine());
}

Resources are closed in reverse order of creation.

Application in this assignment:

try(FileWriter fw = new FileWriter("patients.txt", true)) {
    fw.write(id + "," + name + "," + age + "\n");
}

There is no need to manually call fw.close().

================== 15. BYTE VS CHARACTER STREAMS ===

Byte streams:
Handle raw binary data.

FileInputStream
FileOutputStream

Suitable for images, audio, videos and binary files.

Character streams:
Handle text data.

FileReader
FileWriter
BufferedReader
BufferedWriter

Suitable for text files and patient records.

================== 16. READING THE WHILE CONDITION ==

while((line = br.readLine()) != null)

This statement performs three operations:

1. br.readLine() reads the next line.
2. The line is assigned to variable line.
3. The assigned value is compared with null.

Equivalent code:

String line = br.readLine();

while(line != null) {
    System.out.println(line);
    line = br.readLine();
}

Both implementations perform the same task.

================== 17. FILE PATHS ===================

Relative path:

"patients.txt"

Refers to a file in the current working directory.

Absolute path:

"/home/user/patients.txt"

Windows absolute path:

"C:\\Users\\User\\patients.txt"

Double backslashes are required in Java strings
to represent literal backslashes.

Relative paths make the program portable.

================== 18. ADDITIONAL FILE OPERATIONS ===

File f = new File("patients.txt");

f.exists();      // Check whether path exists
f.getName();     // Get filename
f.length();      // File size in bytes
f.isFile();      // Check whether regular file
f.isDirectory(); // Check whether directory
f.delete();      // Attempt to delete file

Creating an empty file:

f.createNewFile();

createNewFile() can throw IOException.

================== 19. SCANNER AND VALIDATION =======

Scanner sc = new Scanner(System.in);

int id = sc.nextInt();
String name = sc.next();
int age = sc.nextInt();

next() reads one token.
nextLine() reads the remaining line.

Our program accepts single-word patient names
to keep the implementation simple.

Validation:

if(age <= 0 || age > 120)

If either condition is true, age is invalid.

The accepted age range is an example.

Additional possible validation:

if(id <= 0)
    System.out.println("Invalid ID");

if(name.trim().isEmpty())
    System.out.println("Invalid name");

These checks are optional improvements.

================== 20. PROGRAM WORKING ==============

1. Create custom InvalidAgeException class.
2. Define validate() method.
3. Create Scanner and display menu.
4. Accept patient ID, name and age.
5. Validate age using custom exception.
6. Open patients.txt in append mode.
7. Write patient record to the file.
8. Automatically close FileWriter.
9. Open file using BufferedReader when requested.
10. Read each line until EOF.
11. Handle exceptions using catch blocks.
12. Repeat until user selects Exit.

================== 21. DRY RUN ======================

Choice: 1

Enter ID, Name, Age:
101 Yash 21

validate(21):
Valid.

FileWriter opens patients.txt in append mode.

Record written:
101,Yash,21

Output:
Patient saved

-----------------------------------------------

Choice: 1

Enter ID, Name, Age:
102 Rahul -5

validate(-5):

throw new InvalidAgeException("Invalid age");

Control moves to catch block.

Output:
Invalid age

No record is written to the file.

-----------------------------------------------

Choice: 1

Enter ID, Name, Age:
103 Amit 30

Output:
Patient saved

-----------------------------------------------

Choice: 2

File contents displayed:

101,Yash,21
103,Amit,30

BufferedReader reads both lines.
Next readLine() returns null.
Loop stops and resource closes automatically.

-----------------------------------------------

Choice: 3

Program terminates.
The patients.txt file remains saved.

================== 22. TIME COMPLEXITY ==============

Let n = number of patient records.

Validating age: O(1)
Adding record: O(1) for fixed-size records
Displaying records: O(n)

The program reads records one line at a time.

Auxiliary space is approximately O(1) for
bounded-length records.

Persistent file storage: O(n)

================== 23. VIVA QUESTIONS ===============

Q. What is an exception?
An event that interrupts normal program execution.

Q. What is exception handling?
Detecting and responding to exceptional conditions.

Q. Difference between Error and Exception?
Errors generally represent serious system problems.
Exceptions represent conditions applications
may handle.

Q. Difference between checked and unchecked?
Checked exceptions must be handled or declared.
Unchecked exceptions do not have that requirement.

Q. What is a custom exception?
An application-specific, user-defined exception.

Q. How do you create a custom checked exception?
Extend the Exception class.

Q. How do you create a custom unchecked exception?
Extend RuntimeException.

Q. Why use super(msg)?
To initialize the parent exception's error message.

Q. What is getMessage()?
Returns the exception's detail message.

Q. Difference between throw and throws?
throw explicitly throws an exception.
throws declares possible method exceptions.

Q. Can a try have multiple catch blocks?
Yes.

Q. Can try exist without catch?
Yes, with finally, or as try-with-resources.

Q. What is finally?
A block normally executed after try and catch,
often used for cleanup.

Q. What is try-with-resources?
A mechanism that automatically closes resources.

Q. What is AutoCloseable?
An interface defining the close() method,
used by try-with-resources.

Q. Why use file handling?
To store data permanently.

Q. Difference between FileReader and FileWriter?
FileReader reads text.
FileWriter writes text.

Q. Why use BufferedReader?
Efficient reading and support for readLine().

Q. What is a buffer?
Temporary memory used to reduce frequent
underlying input/output operations.

Q. What is append mode?
Adding new data without overwriting old data.

Q. What does true mean in FileWriter?
It enables append mode.

Q. What happens if patients.txt does not exist?
FileWriter attempts to create it.
FileReader throws FileNotFoundException.

Q. What is EOF?
End of file.

Q. What does readLine() return at EOF?
null.

Q. What does read() return at EOF?
-1.

Q. Why use IOException?
To handle failures during file operations.

Q. Difference between flush() and close()?
flush() sends pending buffered output.
close() releases the resource and flushes
output where applicable.

Q. Difference between byte and character streams?
Byte streams handle binary bytes.
Character streams handle text characters.

Q. What is exception propagation?
An unhandled exception travels to the
calling method.

Q. Why validate before writing to a file?
To prevent invalid records from being stored.

Q. Will records remain after program termination?
Yes, because they are stored in a file.

================== 24. COMMON MISTAKES ==============

1. Forgetting import java.io.*;
2. Confusing throw and throws.
3. Forgetting extends Exception.
4. Forgetting super(msg).
5. Not handling checked exceptions.
6. Using FileWriter without append mode.
7. Forgetting \n between patient records.
8. Comparing readLine() with -1 instead of null.
9. Using FileReader without handling IOException.
10. Placing general catch before specific catch.
11. Forgetting to validate age before writing.
12. Forgetting to close resources when not
    using try-with-resources.

================== 25. LIMITATIONS ==================

- Accepts single-word patient names.
- Validates age but not duplicate IDs.
- No update, search or delete functionality.
- Records are stored as plain text.
- No authentication or encryption.
- Invalid non-numeric menu input is not handled
  because menu input occurs outside the try block.
- This is an educational implementation, not a
  production-ready hospital record system.

================== 26. EXECUTION ====================

Filename:
ass5.java

Compile:
javac ass5.java

Run:
java ass5

A patients.txt file is automatically created
after successfully adding the first record.

Ubuntu command to view file:
cat patients.txt

Windows CMD command:
type patients.txt

No external dependencies required.

====================================================
                 END OF ASSIGNMENT 5
====================================================
*/
