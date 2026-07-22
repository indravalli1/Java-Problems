//17. Restaurant Bill Generator
import java.util.Scanner;
    public class RestaurantBill {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine();

            System.out.print("Enter Item Name: ");
            String itemName = sc.nextLine();

            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();

            System.out.print("Enter Price of One Item: ");
            double price = sc.nextDouble();

            double totalBill = quantity * price;

            System.out.println("\n------ RESTAURANT BILL ------");
            System.out.println("Customer : " + customerName);
            System.out.println("Item     : " + itemName);
            System.out.println("Quantity : " + quantity);
            System.out.println("Price    : " + price);
            System.out.println("Total Bill = " + totalBill);
        }
    }

