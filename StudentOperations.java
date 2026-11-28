
package studentmanagement;

public interface StudentOperations {

    void addStudent(Student student);

    void viewAllStudents();

    void searchStudent(int studentId);

    void updateStudent(int studentId);

    void deleteStudent(int studentId);
}
