package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    /**
     * Constructor with studentName, gender, address, and department.
     * Automatically generates a 6-digit studentId starting with 'S' (e.g., S000001).
     */
    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId);
        nextId++;
        this.studentName = studentName;
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Registers a course for this student.
     */
    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        // 1. Add the course to the student's list
        registeredCourses.add(course);

        // 2. Add this student to the course's registeredStudents list
        course.getRegisteredStudents().add(this);

        // 3. Append null for the scores of each assignment in the course
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        return true;
    }

    /**
     * Drops a course for this student.
     */
    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        // Remove the course from the student's list
        registeredCourses.remove(course);

        // Remove this student from the course's registeredStudents list
        course.getRegisteredStudents().remove(this);

        return true;
    }

    /**
     * Converts a student to a simple string with only studentId, studentName, and departmentName.
     */
    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "null";
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", departmentName='" + deptName + '\'' +
                '}';
    }

    /**
     * Custom toString showing full student details and simplified course info
     * (prevents infinite recursion between Student and Course).
     */
    @Override
    public String toString() {
        String coursesString = "[";
        for (int i = 0; i < registeredCourses.size(); i++) {
            Course c = registeredCourses.get(i);
            String courseDeptName = (c.getDepartment() != null) ? c.getDepartment().getDepartmentName() : "null";

            coursesString += "{courseId='" + c.getCourseId() + '\'' +
                    ", courseName='" + c.getCourseName() + '\'' +
                    ", departmentName='" + courseDeptName + "'}";

            if (i < registeredCourses.size() - 1) {
                coursesString += ", ";
            }
        }
        coursesString += "]";

        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=" + coursesString +
                '}';
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

}

