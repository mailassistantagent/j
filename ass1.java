import java.util.Scanner;

public class ass1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] days = new double[31][3];
        String[] cat = {"Food", "Travel", "Shopping"};
        int ch;
        do {
            System.out.println("\n1.Add 2.Category totals 3.High/Low day 4.Exit");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.print("Day (1-31), category (1.Food 2.Travel 3.Shopping), amount: ");
                    int d = sc.nextInt(), c = sc.nextInt();
                    double a = sc.nextDouble();
                    if (d >= 1 && d <= 31 && c >= 1 && c <= 3 && a > 0)
                        days[d-1][c-1] += a;
                    else System.out.println("Invalid expense");
                    break;
                case 2:
                    for (int j = 0; j < 3; j++) {
                        double total = 0;
                        for (int i = 0; i < 31; i++) total += days[i][j];
                        System.out.printf("%s: %.2f%n", cat[j], total);
                    }
                    break;
                case 3:
                    double max = 0, min = Double.MAX_VALUE;
                    int high = -1, low = -1;
                    for (int i = 0; i < 31; i++) {
                        double total = days[i][0] + days[i][1] + days[i][2];
                        if (total == 0) continue;
                        if (total > max) { max = total; high = i+1; }
                        if (total < min) { min = total; low = i+1; }
                    }
                    if (high == -1) System.out.println("No expenses yet");
                    else System.out.printf("Highest: Day %d = %.2f%nLowest: Day %d = %.2f%n", high, max, low, min);
                    break;
                case 4: break;
                default: System.out.println("Invalid choice");
            }
        } while (ch != 4);
    }
}

/*
ASSIGNMENT 1 - PERSONAL FINANCE TRACKER
Run: javac ass1.java && java ass1
1. days[31][3] has one row per day and one column per category.
2. Day 1, Food is days[0][0]. += adds expenses instead of replacing them.
3. Category totals: fix a column j and sum all 31 rows using a nested loop.
4. Daily totals: add the three columns of each row, then compare with max/min.
5. Days without expenses are ignored for lowest/highest; ties keep the first day.
6. do-while and switch make the menu repeat until Exit. Inputs are numeric.
Try: 1, then 1 1 100; 1, then 2 2 50; 2; 3; 4.
*/
