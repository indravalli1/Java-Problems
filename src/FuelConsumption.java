//18. Fuel Consumption
import java.util.Scanner;
    public class FuelConsumption {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Distance Travelled (km): ");
            double distance = sc.nextDouble();

            System.out.print("Enter Fuel Consumed (liters): ");
            double fuel = sc.nextDouble();

            double mileage = distance / fuel;

            System.out.println("Mileage = " + mileage + " km/l");
        }
    }

