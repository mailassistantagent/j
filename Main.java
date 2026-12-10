
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] days = new double[31];
        double[] total = new double[3];
        String[] cat = {"Food", "Travel", "Shopping"};

        while (true) {
            System.out.println("\n1.Add Expense\n2.Category Totals\n3.Highest and Lowest\n4.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.println("Enter day (1-31):");
                int d = sc.nextInt();

                System.out.println("1.Food 2.Travel 3.Shopping");
                int c = sc.nextInt();

                System.out.println("Enter amount:");
                double a = sc.nextDouble();

                if (d >= 1 && d <= 31 && c >= 1 && c <= 3 && a > 0) {
                    days[d-1] += a;
                    total[c-1] += a;
                } else {
                    System.out.println("Invalid input");
                }
            }
            else if (ch == 2) {
                for (int i = 0; i < 3; i++)
                    System.out.println(cat[i] + ": " + total[i]);
            }
            else if (ch == 3) {
                int high = -1, low = -1;

                for (int i = 0; i < 31; i++) {
                    if (days[i] == 0) continue;

                    if (high == -1 || days[i] > days[high])
                        high = i;

                    if (low == -1 || days[i] < days[low])
                        low = i;
                }

                if (high == -1)
                    System.out.println("No expenses recorded");
                else {
                    System.out.println("Highest: Day " + (high+1) + " Rs." + days[high]);
                    System.out.println("Lowest: Day " + (low+1) + " Rs." + days[low]);
                }
            }
            else if (ch == 4)
                break;
            else
                System.out.println("Invalid choice");
        }
        sc.close();
    }
}
