
package com.pgcrp.studentperformancemanagement;

public class Student {

    private int studentId;
    private String studentName;
    private String department;
    private int semester;
    private int subject1;
    private int subject2;
    private int subject3;

    public Student(int studentId, String studentName,
                   String department, int semester,
                   int subject1, int subject2, int subject3) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public int getSubject1() {
        return subject1;
    }

    public int getSubject2() {
        return subject2;
    }

    public int getSubject3() {
        return subject3;
    }

    public int getTotalMarks() {
        return subject1 + subject2 + subject3;
    }

    public double getPercentage() {
        return getTotalMarks() / 3.0;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId +
                " | Name: " + studentName +
                " | Department: " + department +
                " | Semester: " + semester +
                " | Marks: " + subject1 + ", " +
                subject2 + ", " + subject3 +
                " | Total: " + getTotalMarks() +
                " | Percentage: " +
                String.format("%.2f", getPercentage()) + "%";
    }
}
