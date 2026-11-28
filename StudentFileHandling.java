
import java.io.*;

public class StudentFileHandling {
    public static void main(String[] args) {

        try {
            // Creating a file and writing student information
            FileWriter writer = new FileWriter("student.txt");

            writer.write("Student ID: 101\n");
            writer.write("Student Name: Rahul Sharma\n");
            writer.write("Course: Computer Engineering\n");
            writer.write("Marks: 85\n");

            writer.close();

            System.out.println("Student information written successfully.");

            // Reading data from the file
            FileReader reader = new FileReader("student.txt");
            BufferedReader br = new BufferedReader(reader);

            String line;

            System.out.println("\n----- Student Records -----");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
