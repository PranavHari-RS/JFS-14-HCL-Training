
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.DoubleSummaryStatistics;
import java.util.Optional;

public class StudentManagement2Application {

    record Student(int studentId, String name, double marks) {}

    // Switch expression to calculate grades
    public static String calculateGrade(double marks) {

        if (marks < 0 || marks > 100) {
            return "Invalid Marks";
        }

        return switch ((int) marks / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            case 5 -> "E";
            default -> "F";
        };
    }

    public static void main(String[] args) {

        // Question 1: Create and store at least 10 students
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

        // Question 2: Predicate, Function and Consumer

        // Predicate: Filter students scoring 50 or above
        Predicate<Student> passedStudent =
                student -> student.marks() >= 50;

        // Function: Convert Student into display string
        Function<Student, String> studentDetails =
                student -> "ID: " + student.studentId()
                        + ", Name: " + student.name()
                        + ", Marks: " + student.marks();

        // Consumer: Print student details
        Consumer<String> printStudent = System.out::println;

        System.out.println("\nPASSED STUDENTS");
        System.out.println("------------------------------");

        students.stream()
                .filter(passedStudent)
                .map(studentDetails)
                .forEach(printStudent);


        // Question 3: Stream API - Student Performance

        long passedCount = students.stream()
                .filter(student -> student.marks() >= 50)
                .count();

        DoubleSummaryStatistics statistics = students.stream()
                .mapToDouble(Student::marks)
                .summaryStatistics();

        double highestMark = statistics.getMax();
        double averageMark = statistics.getAverage();

        System.out.println("\nSTUDENT PERFORMANCE");
        System.out.println("------------------------------");
        System.out.println("Passed Students: " + passedCount);
        System.out.println("Highest Mark: " + highestMark);
        System.out.printf("Average Mark: %.2f%n", averageMark);


        // Question 4: Optional - Search student by ID

        int searchId = 101;

        Optional<Student> searchedStudent = students.stream()
                .filter(student -> student.studentId() == searchId)
                .findFirst();

        String searchResult = searchedStudent
                .map(student -> "Student Found: " + student.name()
                        + " | Marks: " + student.marks())
                .orElse("Student not found with ID: " + searchId);

        System.out.println("\nSTUDENT SEARCH");
        System.out.println("------------------------------");
        System.out.println(searchResult);


        // Question 5: Text Blocks and Switch Expression

        System.out.println("\nSTUDENT REPORT");
        System.out.println("==============================");

        students.forEach(student -> {

            String grade = calculateGrade(student.marks());

            String report = """
                    Student ID : %d
                    Name       : %s
                    Marks      : %.2f
                    Grade      : %s
                    ------------------------------
                    """.formatted(
                    student.studentId(),
                    student.name(),
                    student.marks(),
                    grade
            );

            System.out.println(report);
        });
    }
}
