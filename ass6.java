import java.util.*;
import java.util.stream.Collectors;

public class ass6 {
    static class Employee {
        String name, dept;
        double salary;
        Employee(String n, String d, double s) { name=n; dept=d; salary=s; }
    }
    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
            new Employee("Ana", "IT", 50000),
            new Employee("Ben", "IT", 60000),
            new Employee("Sam", "HR", 40000),
            new Employee("Ria", "Sales", 45000));
        Map<String, Double> avg = list.stream().collect(
            Collectors.groupingBy(e -> e.dept, Collectors.averagingDouble(e -> e.salary)));
        System.out.println("Average salary: " + avg);
        Map<String, Long> count = list.stream().collect(
            Collectors.groupingBy(e -> e.dept, Collectors.counting()));
        long max = Collections.max(count.values());
        long min = Collections.min(count.values());
        System.out.println("Headcount: " + count);
        System.out.println("Highest headcount:");
        count.entrySet().stream().filter(e -> e.getValue() == max)
            .forEach(e -> System.out.println(e.getKey()));
        System.out.println("Lowest headcount:");
        count.entrySet().stream().filter(e -> e.getValue() == min)
            .forEach(e -> System.out.println(e.getKey()));
        Scanner sc = new Scanner(System.in);
        System.out.print("Salary threshold: ");
        double limit = sc.nextDouble();
        list.stream().filter(e -> e.salary >= limit)
            .forEach(e -> System.out.println(e.name + " " + e.salary));
    }
}

/*
ASSIGNMENT 6 - EMPLOYEE DATA INSIGHTS USING STREAMS
Run: javac ass6.java && java ass6
1. Employee objects are stored in List<Employee> using a small sample dataset.
2. stream() processes elements declaratively. e -> e.dept is a lambda expression.
3. collect(groupingBy(..., averagingDouble(...))) groups salaries by department
   and returns a Map of department to average salary.
4. groupingBy + counting creates department headcounts. max/min find the extremes.
5. entrySet().stream().filter prints every department tied at either extreme.
6. filter(e -> e.salary >= limit) selects matching employees; forEach prints them.
Try threshold 45000. IT average=55000, IT highest count, HR/Sales lowest count.
*/
