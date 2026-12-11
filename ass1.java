import java.util.Scanner;

public class ass1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] days = new double[31];
        double[] total = new double[3];
        int ch;

        do {
            System.out.println("1.Add 2.Totals 3.High/Low 4.Exit");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Enter day, category, amount:");
                    int d = sc.nextInt();
                    int c = sc.nextInt();
                    double a = sc.nextDouble();

                    if (d >= 1 && d <= 31 && c >= 1 && c <= 3 && a > 0) {
                        days[d - 1] += a;
                        total[c - 1] += a;
                    } else
                        System.out.println("Invalid input");
                    break;

                case 2:
                    System.out.println("Food: " + total[0]);
                    System.out.println("Travel: " + total[1]);
                    System.out.println("Shopping: " + total[2]);
                    break;

                case 3:
                    double max = 0, min = Double.MAX_VALUE;
                    int high = -1, low = -1;

                    for (int i = 0; i < 31; i++) {
                        if (days[i] == 0)
                            continue;

                        if (days[i] > max) {
                            max = days[i];
                            high = i + 1;
                        }

                        if (days[i] < min) {
                            min = days[i];
                            low = i + 1;
                        }
                    }

                    if (high == -1)
                        System.out.println("No expenses");
                    else {
                        System.out.println("Highest day: " + high + " Amount: " + max);
                        System.out.println("Lowest day: " + low + " Amount: " + min);
                    }
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (ch != 4);
        sc.close();
    }
}

/*
 * ===========================================================
 * ASSIGNMENT 1 - EXPENSE TRACKER
 * ===========================================================
 * 
 * AIM:
 * Implement an expense tracker that allows users to enter
 * expenses under different categories using arrays, loops,
 * conditionals and a menu-driven interface.
 * 
 * PROBLEM STATEMENT:
 * 1. Store daily expenses.
 * 2. Display category-wise totals.
 * 3. Identify highest and lowest expense days.
 * 4. Provide a menu-driven interface.
 * 
 * ===========================================================
 * 1. BASIC JAVA THEORY
 * ===========================================================
 * 
 * JAVA:
 * Java is a high-level, object-oriented, class-based and
 * platform-independent programming language.
 * 
 * Java source code is compiled into bytecode, which is
 * executed by the Java Virtual Machine (JVM).
 * 
 * Java source code (.java)
 * |
 * | javac (Compiler)
 * v
 * Bytecode (.class)
 * |
 * | JVM
 * v
 * Program Output
 * 
 * JDK - Java Development Kit:
 * Contains tools required to develop Java applications,
 * including the Java compiler and runtime.
 * 
 * JRE - Java Runtime Environment:
 * Provides the environment required to execute Java programs.
 * 
 * JVM - Java Virtual Machine:
 * Executes Java bytecode.
 * 
 * Java is platform-independent because the same bytecode
 * can execute on different operating systems with a
 * compatible JVM.
 * 
 * ===========================================================
 * 2. BASIC JAVA STRUCTURE
 * ===========================================================
 * 
 * Syntax:
 * 
 * import java.util.Scanner;
 * 
 * public class ass1 {
 * public static void main(String[] args) {
 * System.out.println("Hello");
 * }
 * }
 * 
 * Explanation:
 * 
 * import:
 * Used to access classes from other packages.
 * 
 * java.util:
 * A Java package containing utility classes such as Scanner,
 * ArrayList, HashMap, Arrays, etc.
 * 
 * class:
 * Blueprint used to define objects, variables and methods.
 * 
 * public:
 * Access modifier that allows access from other classes.
 * 
 * static:
 * Allows a method to belong to the class rather than
 * an individual object.
 * 
 * void:
 * Indicates that a method does not return any value.
 * 
 * main:
 * Entry point of a conventional Java application.
 * 
 * String[] args:
 * Stores command-line arguments.
 * 
 * System.out.println():
 * Displays output followed by a new line.
 * 
 * System.out.print():
 * Displays output without moving to the next line.
 * 
 * IMPORTANT:
 * If the public class name is ass1, the filename must
 * be ass1.java.
 * 
 * Java is case-sensitive.
 * 
 * ===========================================================
 * 3. VARIABLES AND DATA TYPES
 * ===========================================================
 * 
 * A variable is a named memory location used to store data.
 * 
 * Syntax:
 * dataType variableName = value;
 * 
 * Examples:
 * 
 * int day = 5;
 * double amount = 250.50;
 * char category = 'F';
 * boolean running = true;
 * String name = "Food";
 * 
 * Primitive data types:
 * 
 * byte - 8-bit integer
 * short - 16-bit integer
 * int - 32-bit integer
 * long - 64-bit integer
 * float - 32-bit floating point
 * double - 64-bit floating point
 * char - 16-bit UTF-16 code unit
 * boolean - true or false
 * 
 * Non-primitive types:
 * String, arrays, classes, objects, interfaces, etc.
 * 
 * Why use int?
 * Day numbers, menu choices and category numbers
 * are whole numbers.
 * 
 * Why use double?
 * Expense amounts may contain decimal values.
 * 
 * Example:
 * double amount = 125.75;
 * 
 * For real financial applications, BigDecimal is generally
 * preferred to avoid floating-point rounding errors.
 * Double is sufficient for this basic practical.
 * 
 * ===========================================================
 * 4. SCANNER CLASS
 * ===========================================================
 * 
 * Scanner is used to accept input from the user.
 * 
 * Import:
 * import java.util.Scanner;
 * 
 * Create Scanner object:
 * 
 * Scanner sc = new Scanner(System.in);
 * 
 * System.in represents the standard input stream.
 * 
 * Common Scanner methods:
 * 
 * sc.nextInt(); // Accept integer
 * sc.nextDouble(); // Accept decimal number
 * sc.nextFloat(); // Accept float
 * sc.next(); // Accept a single token
 * sc.nextLine(); // Accept a complete line
 * sc.nextBoolean(); // Accept true or false
 * 
 * Example:
 * 
 * int day = sc.nextInt();
 * double amount = sc.nextDouble();
 * 
 * Difference between next() and nextLine():
 * 
 * Input: Hello World
 * 
 * next() returns "Hello".
 * nextLine() returns "Hello World" when reading the full line.
 * 
 * When nextLine() is used after nextInt(), a leftover
 * newline may need to be consumed using sc.nextLine().
 * 
 * Closing Scanner:
 * 
 * sc.close();
 * 
 * ===========================================================
 * 5. ARRAYS
 * ===========================================================
 * 
 * An array is a fixed-size collection of elements of
 * the same data type.
 * 
 * Arrays are used to store multiple values under
 * a single variable name.
 * 
 * Syntax:
 * 
 * dataType[] arrayName = new dataType[size];
 * 
 * Examples:
 * 
 * int[] marks = new int[5];
 * 
 * double[] days = new double[31];
 * 
 * double[] total = new double[3];
 * 
 * Array indexing starts from 0.
 * 
 * For an array of size 5:
 * 
 * Index: 0 1 2 3 4
 * Value: 10 20 30 40 50
 * 
 * Accessing elements:
 * 
 * marks[0]; // First element
 * marks[4]; // Last element
 * 
 * Updating elements:
 * 
 * marks[0] = 90;
 * 
 * Adding to existing value:
 * 
 * marks[0] += 10;
 * 
 * Equivalent to:
 * 
 * marks[0] = marks[0] + 10;
 * 
 * Finding array length:
 * 
 * marks.length;
 * 
 * Notice that length is a property, not a method.
 * 
 * Correct:
 * marks.length
 * 
 * Incorrect:
 * marks.length()
 * 
 * Array initialization:
 * 
 * int[] arr = {10, 20, 30};
 * 
 * Default values of newly created arrays:
 * 
 * int -> 0
 * double -> 0.0
 * boolean -> false
 * Objects -> null
 * 
 * Accessing an invalid index causes
 * ArrayIndexOutOfBoundsException.
 * 
 * Example:
 * 
 * int[] arr = new int[5];
 * 
 * arr[5] = 10; // Invalid because last index is 4.
 * 
 * Advantages of arrays:
 * 1. Easy to implement.
 * 2. Direct access using indexes.
 * 3. Efficient access, O(1).
 * 4. Store multiple values of the same type.
 * 
 * Disadvantages:
 * 1. Fixed size.
 * 2. Cannot automatically expand.
 * 3. Inserting and deleting in the middle may be costly.
 * 
 * ===========================================================
 * 6. ARRAYS USED IN THIS ASSIGNMENT
 * ===========================================================
 * 
 * We use two independent one-dimensional arrays.
 * 
 * ARRAY 1:
 * 
 * double[] days = new double[31];
 * 
 * Purpose:
 * Stores total expenses for each day of a month.
 * 
 * Index: 0 1 2 ... 30
 * Day: 1 2 3 ... 31
 * Amount: 0.0 0.0 0.0 ... 0.0
 * 
 * If the user enters an expense of Rs. 200 on day 3:
 * 
 * days[3 - 1] += 200;
 * 
 * Therefore:
 * 
 * days[2] = 200;
 * 
 * Why day - 1?
 * 
 * User enters days from 1 to 31.
 * Array indexes range from 0 to 30.
 * 
 * Hence we subtract 1 to convert the day number
 * into the correct array index.
 * 
 * 
 * ARRAY 2:
 * 
 * double[] total = new double[3];
 * 
 * Purpose:
 * Stores the monthly total of each expense category.
 * 
 * Index Category
 * 0 Food
 * 1 Travel
 * 2 Shopping
 * 
 * If the user selects category 2 (Travel):
 * 
 * total[2 - 1] += amount;
 * 
 * Therefore:
 * 
 * total[1] += amount;
 * 
 * 
 * IMPORTANT LOGIC:
 * 
 * The two arrays are independent.
 * 
 * days[] stores how much money was spent on each day.
 * 
 * total[] stores how much money was spent under each
 * category across all days.
 * 
 * Every expense updates both arrays.
 * 
 * Example:
 * 
 * Day 1, Food, 100
 * 
 * days[0] += 100;
 * total[0] += 100;
 * 
 * Day 1, Travel, 200
 * 
 * days[0] += 200;
 * total[1] += 200;
 * 
 * Now:
 * 
 * days[] = {300, 0, 0, ...}
 * 
 * total[] = {100, 200, 0}
 * 
 * Day 1 total is 300.
 * Food total is 100.
 * Travel total is 200.
 * 
 * The expense is not counted twice in the actual total.
 * The arrays represent two different summaries.
 * 
 * Sum of all elements in days[] should equal the
 * sum of all elements in total[].
 * 
 * ===========================================================
 * 7. OPERATORS
 * ===========================================================
 * 
 * Arithmetic operators:
 * 
 * + Addition
 * - Subtraction
 * Multiplication
 * / Division
 * % Remainder
 * 
 * Assignment operators:
 * 
 * = Assignment
 * += Add and assign
 * -= Subtract and assign
 * = Multiply and assign
 * /= Divide and assign
 * 
 * Relational operators:
 * 
 * > Greater than
 * < Less than
 * >= Greater than or equal to
 * <= Less than or equal to
 * == Equal to
 * != Not equal to
 * 
 * Logical operators:
 * 
 * && Logical AND
 * || Logical OR
 * ! Logical NOT
 * 
 * Increment and decrement:
 * 
 * i++;
 * i--;
 * 
 * Example:
 * 
 * if(d >= 1 && d <= 31)
 * 
 * Both conditions must be true.
 * 
 * Example:
 * 
 * if(c == 1 || c == 2)
 * 
 * At least one condition must be true.
 * 
 * Difference between = and ==:
 * 
 * = assigns a value.
 * == compares values.
 * 
 * ===========================================================
 * 8. CONDITIONAL STATEMENTS
 * ===========================================================
 * 
 * Conditionals allow the program to make decisions.
 * 
 * IF:
 * 
 * if(condition) {
 * statements;
 * }
 * 
 * IF-ELSE:
 * 
 * if(condition) {
 * statements;
 * }
 * else {
 * statements;
 * }
 * 
 * IF-ELSE-IF:
 * 
 * if(condition1) {
 * statements;
 * }
 * else if(condition2) {
 * statements;
 * }
 * else {
 * statements;
 * }
 * 
 * Application in this assignment:
 * 
 * if(d >= 1 && d <= 31 &&
 * c >= 1 && c <= 3 && a > 0) {
 * 
 * days[d-1] += a;
 * total[c-1] += a;
 * }
 * else {
 * System.out.println("Invalid input");
 * }
 * 
 * The above condition validates:
 * 
 * 1. Day must be between 1 and 31.
 * 2. Category must be between 1 and 3.
 * 3. Expense amount must be positive.
 * 
 * If all conditions are true, the expense is stored.
 * Otherwise, the program displays an error.
 * 
 * Without validation, an invalid day or category could
 * cause ArrayIndexOutOfBoundsException.
 * 
 * ===========================================================
 * 9. LOOPS
 * ===========================================================
 * 
 * Loops are used to execute a block of code repeatedly.
 * 
 * TYPES OF LOOPS:
 * 
 * -----------------------------------------------------------
 * A. FOR LOOP
 * -----------------------------------------------------------
 * 
 * Syntax:
 * 
 * for(initialization; condition; update) {
 * statements;
 * }
 * 
 * Example:
 * 
 * for(int i = 0; i < 31; i++) {
 * System.out.println(days[i]);
 * }
 * 
 * Working:
 * 
 * 1. Initialize i = 0.
 * 2. Check whether i < 31.
 * 3. Execute loop body.
 * 4. Increment i.
 * 5. Repeat until the condition becomes false.
 * 
 * Used when the number of iterations is known.
 * 
 * -----------------------------------------------------------
 * B. WHILE LOOP
 * -----------------------------------------------------------
 * 
 * Syntax:
 * 
 * while(condition) {
 * statements;
 * }
 * 
 * Example:
 * 
 * int i = 0;
 * 
 * while(i < 31) {
 * System.out.println(days[i]);
 * i++;
 * }
 * 
 * The condition is checked before executing the body.
 * 
 * It may execute zero times.
 * 
 * -----------------------------------------------------------
 * C. DO-WHILE LOOP
 * -----------------------------------------------------------
 * 
 * Syntax:
 * 
 * do {
 * statements;
 * } while(condition);
 * 
 * Example:
 * 
 * do {
 * System.out.println("Enter choice");
 * ch = sc.nextInt();
 * } while(ch != 4);
 * 
 * The body executes before checking the condition.
 * 
 * Therefore, it executes at least once.
 * 
 * Why use do-while in this assignment?
 * 
 * The menu must be displayed at least once and must
 * continue displaying until the user selects Exit.
 * 
 * Remember the semicolon after while(condition);
 * 
 * -----------------------------------------------------------
 * D. ENHANCED FOR LOOP (FOR-EACH)
 * -----------------------------------------------------------
 * 
 * Syntax:
 * 
 * for(dataType variable : array) {
 * statements;
 * }
 * 
 * Example:
 * 
 * double sum = 0;
 * 
 * for(double expense : days) {
 * sum += expense;
 * }
 * 
 * Useful for reading all elements without needing indexes.
 * 
 * A normal for loop is preferred when the index is
 * required, such as finding the highest expense day.
 * 
 * ===========================================================
 * 10. SWITCH STATEMENT
 * ===========================================================
 * 
 * Switch is a multi-way selection statement.
 * 
 * It is useful when selecting one action from multiple
 * predefined choices.
 * 
 * Syntax:
 * 
 * switch(variable) {
 * case 1:
 * statements;
 * break;
 * 
 * case 2:
 * statements;
 * break;
 * 
 * default:
 * statements;
 * }
 * 
 * Application:
 * 
 * switch(ch) {
 * case 1:
 * // Add expense
 * break;
 * 
 * case 2:
 * // Display totals
 * break;
 * 
 * case 3:
 * // Display highest and lowest
 * break;
 * 
 * case 4:
 * // Exit
 * break;
 * 
 * default:
 * // Invalid choice
 * }
 * 
 * What is break?
 * 
 * It exits the switch or the nearest enclosing loop.
 * 
 * Without break in a traditional switch, execution
 * may continue into subsequent cases.
 * 
 * This is called fall-through.
 * 
 * What is continue?
 * 
 * It skips the remaining statements in the current
 * loop iteration and proceeds to the next iteration.
 * 
 * What is default?
 * 
 * It executes when none of the case values match.
 * 
 * Difference between switch and if-else:
 * 
 * Switch:
 * Useful for matching fixed values.
 * 
 * If-else:
 * Useful for complex conditions and ranges.
 * 
 * ===========================================================
 * 11. HIGHEST AND LOWEST LOGIC
 * ===========================================================
 * 
 * Suppose daily expenses are:
 * 
 * Day 1 = 300
 * Day 2 = 50
 * Day 3 = 500
 * Day 4 = 100
 * 
 * We need to identify the day with the maximum and
 * minimum expense.
 * 
 * We store the INDEX of the maximum and minimum day
 * rather than only storing their amounts.
 * 
 * int max = -1;
 * int min = -1;
 * 
 * Here -1 means that no valid expense day has
 * been found yet.
 * 
 * Loop through all days:
 * 
 * for(int i = 0; i < days.length; i++) {
 * 
 * if(days[i] > 0) {
 * 
 * if(max == -1 || days[i] > days[max])
 * max = i;
 * 
 * if(min == -1 || days[i] < days[min])
 * min = i;
 * }
 * }
 * 
 * Explanation:
 * 
 * if(days[i] > 0)
 * 
 * Only days with recorded expenses are considered.
 * 
 * if(max == -1 || days[i] > days[max])
 * 
 * If no maximum has been found yet, OR the current
 * expense is greater than the previous maximum,
 * update max to the current index.
 * 
 * if(min == -1 || days[i] < days[min])
 * 
 * If no minimum has been found yet, OR the current
 * expense is smaller than the previous minimum,
 * update min to the current index.
 * 
 * Java uses short-circuit evaluation for ||.
 * 
 * If max == -1 is true, Java does not evaluate
 * days[max], preventing access to an invalid index.
 * 
 * The same applies to min.
 * 
 * Example dry run:
 * 
 * i days[i] max index min index
 * 0 300 0 0
 * 1 50 0 1
 * 2 500 2 1
 * 3 100 2 1
 * 
 * Highest expense:
 * 
 * days[max] = days[2] = 500
 * 
 * Highest expense day:
 * 
 * max + 1 = 3
 * 
 * Lowest expense:
 * 
 * days[min] = days[1] = 50
 * 
 * Lowest expense day:
 * 
 * min + 1 = 2
 * 
 * Why add 1?
 * 
 * Array indexes start from 0, but day numbers start
 * from 1.
 * 
 * NOTE:
 * This implementation ignores days with zero expenses
 * when calculating the lowest expense day.
 * 
 * If the examiner wants zero-expense days to be included,
 * initialize max and min to 0 and compare every array
 * element without checking days[i] > 0.
 * 
 * In case of equal amounts, the first matching day
 * is retained because we use > and < instead of >=
 * and <=.
 * 
 * ===========================================================
 * 12. COMPLETE ALGORITHM
 * ===========================================================
 * 
 * Step 1:
 * Start the program.
 * 
 * Step 2:
 * Create Scanner object.
 * 
 * Step 3:
 * Create an array of size 31 to store daily totals.
 * 
 * Step 4:
 * Create an array of size 3 to store category totals.
 * 
 * Step 5:
 * Display the following menu:
 * 
 * 1. Add expense
 * 2. Category-wise totals
 * 3. Highest and lowest expense days
 * 4. Exit
 * 
 * Step 6:
 * Accept the user's choice.
 * 
 * Step 7:
 * If choice is 1:
 * Accept day, category and amount.
 * Validate input.
 * Add amount to daily and category arrays.
 * 
 * Step 8:
 * If choice is 2:
 * Display category-wise totals.
 * 
 * Step 9:
 * If choice is 3:
 * Traverse daily expense array.
 * Identify maximum and minimum expense days.
 * Display results.
 * 
 * Step 10:
 * If choice is 4:
 * Exit.
 * 
 * Step 11:
 * For other choices, display an invalid choice message.
 * 
 * Step 12:
 * Repeat until the user selects Exit.
 * 
 * Step 13:
 * Close Scanner and stop.
 * 
 * ===========================================================
 * 13. PROGRAM FLOWCHART
 * ===========================================================
 * 
 * START
 * |
 * Initialize arrays
 * |
 * Display menu
 * |
 * Accept choice
 * |
 * +------------+-------------+
 * | | |
 * Add Totals High/Low
 * | | |
 * Validate Display Traverse
 * | totals array
 * Update | |
 * arrays | Display
 * | | results
 * +------------+-------------+
 * |
 * Return to menu
 * 
 * If choice == 4
 * |
 * END
 * 
 * ===========================================================
 * 14. COMPLETE JAVA PROGRAM
 * ===========================================================
 */