//12. Classroom Marks Ran
import java.util.Scanner;
    public class ClassroomMarks {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Number of Students: ");
            int numberOfStudents = sc.nextInt();

            int[] marks = new int[numberOfStudents];

            int totalMarks = 0;

            System.out.println("Enter Student Marks:");

            for (int i = 0; i < numberOfStudents; i++) {
                marks[i] = sc.nextInt();
                totalMarks += marks[i];
            }

            int topperMarks = marks[0];

            for (int i = 1; i < numberOfStudents; i++) {
                if (marks[i] > topperMarks) {
                    topperMarks = marks[i];
                }
            }

            double classAverage = (double) totalMarks / numberOfStudents;

            System.out.println("Topper Marks = " + topperMarks);
            System.out.println("Class Average = " + classAverage);
        }
    }

