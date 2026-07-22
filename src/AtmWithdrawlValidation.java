//6.ATM Cash Withdrawal Validation
import java.util.Scanner;
    public class AtmWithdrawlValidation {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Account Balance: ");
            double accountBalance = sc.nextDouble();

            System.out.print("Enter Withdrawal Amount: ");
            double withdrawalAmount = sc.nextDouble();

            double minimumBalance = 1000;

            if (withdrawalAmount > accountBalance) {
                System.out.println("Insufficient Balance");
            } else if (accountBalance - withdrawalAmount < minimumBalance) {
                System.out.println("Minimum Balance should be Rs.1000");
            } else {
                System.out.println("Withdrawal Successful");
                System.out.println("Remaining Balance = " + (accountBalance - withdrawalAmount));
            }
        }
    }

