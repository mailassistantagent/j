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
