//10. Cricket Score Analyzer
import java.util.Scanner;
    public class CricketScore {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Number of Players: ");
            int numberOfPlayers = sc.nextInt();

            int[] scores = new int[numberOfPlayers];

            int totalScore = 0;

            System.out.println("Enter Scores:");

            for (int i = 0; i < numberOfPlayers; i++) {
                scores[i] = sc.nextInt();
                totalScore += scores[i];
            }

            int highestScore = scores[0];
            int lowestScore = scores[0];

            for (int i = 1; i < numberOfPlayers; i++) {
                if (scores[i] > highestScore) {
                    highestScore = scores[i];
                }

                if (scores[i] < lowestScore) {
                    lowestScore = scores[i];
                }
            }

            double averageScore = (double) totalScore / numberOfPlayers;

            System.out.println("Highest Score = " + highestScore);
            System.out.println("Lowest Score = " + lowestScore);
            System.out.println("Average Score = " + averageScore);
        }
    }

