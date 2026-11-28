
package studentmanagement;

import java.io.*;
import java.util.*;

public class StudentManager implements StudentOperations {

    private static final String FILE_NAME = "students.txt";

    private final ArrayList<Student> students =
            new ArrayList<Student>();

    private final HashMap<Integer, Student> studentMap =
            new HashMap<Integer, Student>();

    private final HashSet<Integer> studentIds =
            new HashSet<Integer>();

    public StudentManager() {
        loadFromFile();
    }

    @Override
    public synchronized void addStudent(Student student) {

        if (studentIds.contains(student.getStudentId())) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        students.add(student);
        studentMap.put(student.getStudentId(), student);
        studentIds.add(student.getStudentId());

        saveToFile();

        System.out.println("Student added successfully.");
    }

    @Override
    public synchronized void viewAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n========== ALL STUDENTS ==========");

        for (Student student : students) {
            student.displayDetails();
        }

        System.out.println("Total records: " + students.size());
    }

    @Override
    public synchronized void searchStudent(int studentId) {

        Student student = studentMap.get(studentId);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            student.displayDetails();
        }
    }

    @Override
    public synchronized void updateStudent(int studentId) {

        Student student = studentMap.get(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        Scanner input = new Scanner(System.in);

        System.out.println("Enter new details (press Enter to keep current value).");

        System.out.print("New name [" + student.getName() + "]: ");
        String name = input.nextLine().trim();

        if (!name.isEmpty()) {
            student.setName(name);
        }

        System.out.print("New course [" + student.getCourse() + "]: ");
        String course = input.nextLine().trim();

        if (!course.isEmpty()) {
            student.setCourse(course);
        }

        System.out.print("New age [" + student.getAge() + "]: ");
        String ageText = input.nextLine().trim();

        if (!ageText.isEmpty()) {
            try {
                int age = Integer.parseInt(ageText);

                if (age < 1 || age > 120) {
                    System.out.println("Invalid age. Existing age kept.");
                } else {
                    student.setAge(age);
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid age. Existing age kept.");
            }
        }

        System.out.print("New marks [" + student.getMarks() + "]: ");
        String marksText = input.nextLine().trim();

        if (!marksText.isEmpty()) {
            try {
                double marks = Double.parseDouble(marksText);

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid marks. Existing marks kept.");
                } else {
                    student.setMarks(marks);
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid marks. Existing marks kept.");
            }
        }

        saveToFile();

        System.out.println("Student record updated.");
    }

    @Override
    public synchronized void deleteStudent(int studentId) {

        Student student = studentMap.remove(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);
        studentIds.remove(studentId);

        saveToFile();

        System.out.println("Student deleted successfully.");
    }

    public synchronized void saveToFile() {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student student : students) {
                writer.write(student.toFileRecord());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Could not save records: " + e.getMessage());
        }
    }

    private synchronized void loadFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 5) {
                    System.out.println("Skipping invalid record.");
                    continue;
                }

                try {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String course = data[2];
                    int age = Integer.parseInt(data[3]);
                    double marks = Double.parseDouble(data[4]);

                    if (id <= 0 || name.isEmpty() ||
                        course.isEmpty() || age < 1 ||
                        age > 120 || marks < 0 ||
                        marks > 100 || studentIds.contains(id)) {

                        System.out.println("Skipping invalid or duplicate record.");
                        continue;
                    }

                    Student student =
                            new Student(id, name, course, age, marks);

                    students.add(student);
                    studentMap.put(id, student);
                    studentIds.add(id);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid numeric data in file.");
                }
            }

        } catch (IOException e) {
            System.out.println("Could not load records: " + e.getMessage());
        }
    }
}
