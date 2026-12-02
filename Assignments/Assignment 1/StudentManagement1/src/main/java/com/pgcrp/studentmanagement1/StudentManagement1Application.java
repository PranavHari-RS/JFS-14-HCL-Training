
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;

public class StudentManagement1Application {

    record Student(int studentId, String name, double marks) {}

    public static void main(String[] args) {

        List<Student> students = List.of(
                new Student(101, "Arun", 85),
                new Student(102, "Bala", 45),
                new Student(103, "Charan", 67),
                new Student(104, "Divya", 38),
                new Student(105, "Eswar", 92),
                new Student(106, "Farah", 50),
                new Student(107, "Gokul", 72),
                new Student(108, "Hari", 30),
                new Student(109, "Isha", 88),
                new Student(110, "John", 55)
        );

        // Predicate: Filter students scoring 50 or above
        Predicate<Student> passedStudent =
                student -> student.marks() >= 50;

        // Function: Convert student into display string
        Function<Student, String> studentDetails =
                student -> "ID: " + student.studentId()
                        + ", Name: " + student.name()
                        + ", Marks: " + student.marks();

        // Consumer: Print student details
        Consumer<String> printStudent = System.out::println;

        // Stream processing
        students.stream()
                .filter(passedStudent)
                .map(studentDetails)
                .forEach(printStudent);
    }
}
