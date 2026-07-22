//11. Monthly Expense Manager
import java.util.Scanner;
    public class MonthlyExpense {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Number of Days: ");
            int numberOfDays = sc.nextInt();

            double[] expenses = new double[numberOfDays];

            double totalExpense = 0;
            double highestExpense = 0;

            System.out.println("Enter Daily Expenses:");

            for (int i = 0; i < numberOfDays; i++) {
                expenses[i] = sc.nextDouble();
                totalExpense += expenses[i];

                if (i == 0 || expenses[i] > highestExpense) {
                    highestExpense = expenses[i];
                }
            }

            System.out.println("Total Expense = " + totalExpense);
            System.out.println("Highest Expense = " + highestExpense);
        }
    }

