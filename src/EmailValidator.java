//13. Email Validator
import java.util.Scanner;
    public class EmailValidator {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            if (email.contains("@") &&
                    (email.endsWith(".com") ||
                            email.endsWith(".in") ||
                            email.endsWith(".org") ||
                            email.endsWith(".edu"))) {

                System.out.println("Valid Email");
            } else {
                System.out.println("Invalid Email");
            }
        }
    }

