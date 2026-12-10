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
