import java.util.Scanner;
import java.util.ArrayList;

public class Studytracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Subject> subjects = new ArrayList<>();

        while (true) {
            System.out.println("\n Smart Study Tracker!\n");
            System.out.println("1.Add Subject:");
            System.out.println("2.Update Hours");
            System.out.println("3.View Progress");
            System.out.println("4.Exit");
            System.out.println("Choose an option:");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter the subject name:\n");
                    String name = scanner.nextLine();
                    System.out.println("Enter the target hours:\n");
                    int target = scanner.nextInt();
                    scanner.nextLine();

                    subjects.add(new Subject(name, target));
                    System.out.println("subject added!");
                    break;

                case 2:
                    System.out.println("Enter subject name to update:");
                    String updateName = scanner.nextLine();
                    boolean found = false;
                    for (Subject s : subjects) {
                        if (s.name.equalsIgnoreCase(updateName)) {
                            System.out.println("Enter hours to add:");
                            int hours = scanner.nextInt();
                            scanner.nextLine();
                            s.addHours(hours);
                            System.out.println("Hours updated!");
                            found = true;
                            break;

                        }
                    }
                    if (!found) {
                        System.out.println("Subject not found.");
                    }
                    break;

                case 3:
                    System.out.println("Study Progress:");
                    for (Subject s : subjects) {
                        s.showProgress();
                    }
                    break;

                case 4:
                    System.out.println("Keep going sakshi! BTS believes in you!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice . Try again.");

            }

        }

    }
}