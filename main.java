import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> scores = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Display Summary");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Score: ");
                    double score = sc.nextDouble();

                    names.add(name);
                    scores.add(score);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (names.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        System.out.println("\nStudent Records:");
                        for (int i = 0; i < names.size(); i++) {
                            System.out.println(
                                "Name: " + names.get(i) +
                                ", Score: " + scores.get(i)
                            );
                        }
                    }
                    break;

                case 3:
                    if (scores.isEmpty()) {
                        System.out.println("No data available.");
                    } else {
                        double total = 0;
                        double highest = scores.get(0);
                        double lowest = scores.get(0);

                        for (double s : scores) {
                            total += s;

                            if (s > highest)
                                highest = s;

                            if (s < lowest)
                                lowest = s;
                        }

                        double average = total / scores.size();

                        System.out.println("\n===== Summary Report =====");
                        System.out.println("Total Students: " + scores.size());
                        System.out.printf("Average Score: %.2f%n", average);
                        System.out.println("Highest Score: " + highest);
                        System.out.println("Lowest Score: " + lowest);
                    }
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}