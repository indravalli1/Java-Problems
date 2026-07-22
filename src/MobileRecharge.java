//2.Mobile Recharge Calculator
import java.util.Scanner;
    public class MobileRecharge {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Recharge Amount: ");
            double recharge = sc.nextDouble();

            System.out.print("Enter GST Percentage: ");
            double gst = sc.nextDouble();

            System.out.print("Enter Current Balance: ");
            double balance = sc.nextDouble();

            System.out.print("Enter Validity (Days): ");
            int validity = sc.nextInt();

            double gstAmount = recharge * gst / 100;
            double payable = recharge + gstAmount;
            double remainingBalance = balance + recharge;

            System.out.println("Final Payable Amount = " + payable);
            System.out.println("Remaining Balance = " + remainingBalance);
            System.out.println("Validity = " + validity + " Days");
        }
    }

