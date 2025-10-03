import java.util.*;
import java.io.*;

public class Studytracker {
    static final String FILE_NAME = "studydata.ser";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Subject> subjects = loadSubjects();

        while (true) {
            System.out.println("\nSmart Study Tracker");
            System.out.println("1. Add Subject");
            System.out.println("2. Update Hours");
            System.out.println("3. View Progress");
            System.out.println("4. Save & Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter subject name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter target hours: ");
                    int target = scanner.nextInt();
                    scanner.nextLine();
                    subjects.add(new Subject(name, target));
                    System.out.println("Subject added.");
                    break;

                case 2:
                    System.out.print("Enter subject name to update: ");
                    String updateName = scanner.nextLine().trim();
                    boolean found = false;
                    for (Subject s : subjects) {
                        if (s.name.equalsIgnoreCase(updateName)) {
                            System.out.print("Enter hours to add: ");
                            int hours = scanner.nextInt();
                            scanner.nextLine();
                            s.addHours(hours);
                            System.out.println("Hours updated.");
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
                    saveSubjects(subjects);
                    System.out.println("Progress saved. Keep going!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void saveSubjects(ArrayList<Subject> subjects) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(subjects);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Subject> loadSubjects() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (ArrayList<Subject>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
}