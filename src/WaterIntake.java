// 1.Water Intake Tracker
import java.util.Scanner;
    public class WaterIntake {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double total = 0;
            System.out.println("Enter water intake (liters) for 7 days:");
            for (int i = 1; i <= 7; i++) {
                System.out.print("Day " + i + ": ");
                total += sc.nextDouble();
            }
            double average = total / 7;
            System.out.println("Total Water Intake = " + total + " liters");
            System.out.println("Average Water Intake = " + average + " liters");
        }
    }

