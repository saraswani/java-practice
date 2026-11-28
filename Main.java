
package studentmanagement;

import java.util.Scanner;

public class Main {

    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        Thread autoSaveThread =
                new Thread(new AutoSaveTask(manager));

        autoSaveThread.setDaemon(true);
        autoSaveThread.start();

        System.out.println("======================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM      ");
        System.out.println("======================================");

        boolean running = true;

        while (running) {

            showMenu();

            int choice = readInt("Choose an option: ");

            switch (choice) {

                case 1:
                    addStudent(manager);
                    break;

                case 2:
                    manager.viewAllStudents();
                    break;

                case 3:
                    int searchId =
                            readInt("Enter student ID to search: ");

                    manager.searchStudent(searchId);
                    break;

                case 4:
                    int updateId =
                            readInt("Enter student ID to update: ");

                    manager.updateStudent(updateId);
                    break;

                case 5:
                    int deleteId =
                            readInt("Enter student ID to delete: ");

                    manager.deleteStudent(deleteId);
                    break;

                case 6:
                    manager.saveToFile();
                    running = false;

                    System.out.println(
                        "Records saved. Thank you for using the system."
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice. Please select 1 to 6."
                    );
            }
        }

        autoSaveThread.interrupt();
        input.close();
    }

    private static void showMenu() {

        System.out.println("\n------------- MAIN MENU -------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("-------------------------------------");
    }

    private static void addStudent(StudentManager manager) {

        System.out.println("\n---------- ADD STUDENT ----------");

        int id = readInt("Enter student ID: ");

        System.out.print("Enter student name: ");
        String name = input.nextLine().trim();

        System.out.print("Enter course: ");
        String course = input.nextLine().trim();

        int age = readInt("Enter age: ");

        double marks = readDouble("Enter marks (0-100): ");

        if (id <= 0) {
            System.out.println("Student ID must be positive.");
            return;
        }

        if (name.isEmpty() || course.isEmpty() ||
            name.contains("|") || course.contains("|")) {

            System.out.println("Invalid name or course.");
            return;
        }

        if (age < 1 || age > 120) {
            System.out.println("Age must be between 1 and 120.");
            return;
        }

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }

        Student student =
                new Student(id, name, course, age, marks);

        manager.addStudent(student);
    }

    private static int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            String value = input.nextLine().trim();

            try {
                return Integer.parseInt(value);

            } catch (NumberFormatException e) {

                System.out.println(
                    "Please enter a valid whole number."
                );
            }
        }
    }

    private static double readDouble(String prompt) {

        while (true) {

            System.out.print(prompt);

            String value = input.nextLine().trim();

            try {
                return Double.parseDouble(value);

            } catch (NumberFormatException e) {

                System.out.println(
                    "Please enter a valid number."
                );
            }
        }
    }
}
