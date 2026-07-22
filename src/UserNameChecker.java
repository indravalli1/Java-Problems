//14. Username Availability Checker
import java.util.Scanner;
    public class UserNameChecker {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String[] usernames = {"ram", "sita", "krishna", "admin"};

            System.out.print("Enter New Username: ");
            String newUsername = sc.nextLine();

            boolean available = true;

            for (int i = 0; i < usernames.length; i++) {
                if (newUsername.equalsIgnoreCase(usernames[i])) {
                    available = false;
                    break;
                }
            }

            if (available) {
                System.out.println("Username Available");
            } else {
                System.out.println("Username Already Exists");
            }
        }
    }

