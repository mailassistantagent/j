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
