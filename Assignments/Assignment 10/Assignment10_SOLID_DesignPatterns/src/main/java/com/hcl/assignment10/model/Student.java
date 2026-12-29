package com.hcl.assignment10.model;

/** Student entity created with the Builder pattern. */
public final class Student {
    private final String studentId;
    private final String name;
    private final String email;
    private final String course;

    private Student(Builder builder) {
        this.studentId = builder.studentId;
        this.name = builder.name;
        this.email = builder.email;
        this.course = builder.course;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String studentId;
        private String name;
        private String email;
        private String course;

        public Builder studentId(String studentId) {
            this.studentId = studentId;
            return this;
        }
        public Builder name(String name) {
            this.name = name;
            return this;
        }
        public Builder email(String email) {
            this.email = email;
            return this;
        }
        public Builder course(String course) {
            this.course = course;
            return this;
        }
        public Student build() {
            return new Student(this);
        }
    }

    @Override
    public String toString() {
        return "Student{studentId='" + studentId + "', name='" + name
                + "', email='" + email + "', course='" + course + "'}";
    }
}
