//15. Sentence Stat
import java.util.Scanner;
    public class SentenceStatistics {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a Sentence: ");
            String sentence = sc.nextLine().toLowerCase();

            int vowels = 0;
            int consonants = 0;
            int spaces = 0;
            int words = 1;

            for (int i = 0; i < sentence.length(); i++) {
                char ch = sentence.charAt(i);

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else if (ch >= 'a' && ch <= 'z') {
                    consonants++;
                } else if (ch == ' ') {
                    spaces++;
                    words++;
                }
            }

            System.out.println("Words = " + words);
            System.out.println("Vowels = " + vowels);
            System.out.println("Consonants = " + consonants);
            System.out.println("Spaces = " + spaces);
        }
    }

