import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n--- Student Grade Tracker ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter marks: ");
                    int mark = sc.nextInt();

                    names.add(name);
                    marks.add(mark);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (names.size() == 0) {
                        System.out.println("No data available!");
                        break;
                    }

                    int total = 0;
                    int highest = marks.get(0);
                    int lowest = marks.get(0);

                    System.out.println("\n--- Student Report ---");
                    for (int i = 0; i < names.size(); i++) {
                        System.out.println(names.get(i) + " : " + marks.get(i));
                        total += marks.get(i);

                        if (marks.get(i) > highest)
                            highest = marks.get(i);
                        if (marks.get(i) < lowest)
                            lowest = marks.get(i);
                    }

                    double average = (double) total / marks.size();

                    System.out.println("\nAverage Marks: " + average);
                    System.out.println("Highest Marks: " + highest);
                    System.out.println("Lowest Marks: " + lowest);
                    break;

                case 3:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}
