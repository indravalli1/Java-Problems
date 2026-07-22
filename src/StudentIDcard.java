//16. Student Information Card
import java.util.Scanner;
    public class StudentIDcard {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Roll Number: ");
            int rollNumber = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Branch: ");
            String branch = sc.nextLine();

            System.out.print("Enter Year: ");
            int year = sc.nextInt();

            System.out.println("\n------ STUDENT ID CARD ------");
            System.out.println("Name        : " + name);
            System.out.println("Roll Number : " + rollNumber);
            System.out.println("Branch      : " + branch);
            System.out.println("Year        : " + year);
        }
    }

