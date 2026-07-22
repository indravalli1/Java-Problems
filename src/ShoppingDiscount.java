//5.Shopping Discount Calculator
import java.util.Scanner;
    public class ShoppingDiscount {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Purchase Amount: ");
            double amount = sc.nextDouble();

            double discount = 0;

            if (amount >= 5000)
                discount = amount * 0.20;
            else if (amount >= 3000)
                discount = amount * 0.15;
            else if (amount >= 1000)
                discount = amount * 0.10;

            double afterDiscount = amount - discount;
            double gst = afterDiscount * 0.18;
            double finalBill = afterDiscount + gst;

            System.out.println("Discount = " + discount);
            System.out.println("GST = " + gst);
            System.out.println("Final Bill = " + finalBill);
        }
    }

