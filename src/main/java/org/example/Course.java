package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(exclude = {"registeredStudents", "assignments"})
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Double> finalScores; // Stores each student's calculated final score
    private static int nextId = 1;

    /**
     * Constructor for Course.
     * Generates courseId like "C-D01-01" and initializes lists as empty ArrayLists.
     */
    public Course(String courseName, double credits, Department department) {
        String deptId = (department != null && department.getDepartmentId() != null)
                ? department.getDepartmentId()
                : "D00";
        this.courseId = String.format("C-%s-%02d", deptId, nextId);
        nextId++;

        this.courseName = courseName;
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * 1. Checks if the sum of weights of all assignments equals 100%.
     */
    public boolean isAssignmentWeightValid() {
        double totalWeight = 0;
        for (Assignment assignment : assignments) {
            totalWeight += assignment.getWeight();
        }
        return totalWeight == 100.0;
    }

    /**
     * 2. Adds a student to the course, adds null to each assignment's scores,
     * and adds null to finalScores.
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        // Also keep Student's registeredCourses list in sync if not already added
        if (!student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);
        return true;
    }

    /**
     * 3. Calculates the weighted average score of each student (rounded to nearest int).
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double weightedSum = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    weightedSum += score * (assignment.getWeight() / 100.0);
                }
            }

            averages[i] = (int) Math.round(weightedSum);
        }

        return averages;
    }

    /**
     * 4. Adds a new assignment to the course and always returns true.
     * Pre-fills null scores for any students already registered in the course.
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment newAssignment = new Assignment(assignmentName, weight);

        // Make sure the new assignment has a null slot for every already-registered student
        for (int i = 0; i < registeredStudents.size(); i++) {
            newAssignment.getScores().add(null);
        }

        assignments.add(newAssignment);
        return true;
    }

    /**
     * 5. Generates random scores for each assignment and calculates finalScores for each student.
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();
        finalScores.clear();
        for (int avg : averages) {
            finalScores.add((double) avg);
        }
    }

    /**
     * 6. Displays the scores of the course in a formatted table.
     */
    public void displayScores() {
        System.out.println("Course: " + courseName + "(" + courseId + ")");

        // Header row
        System.out.printf("%-20s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%-15s", assignment.getAssignmentName());
        }
        System.out.printf("%-15s%n", "Final Score");

        // Student rows
        int[] studentAverages = calcStudentsAverage();
        for (int i = 0; i < registeredStudents.size(); i++) {
            Student s = registeredStudents.get(i);
            System.out.printf("%-20s", s.getStudentName());

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                System.out.printf("%-15s", (score != null ? score : "N/A"));
            }

            System.out.printf("%-15d%n", studentAverages[i]);
        }

        // Average row
        System.out.printf("%-20s", "Average");
        for (Assignment assignment : assignments) {
            int avg = (int) Math.round(assignment.calcAssignmentAvg());
            System.out.printf("%-15d", avg);
        }
        System.out.println();
    }

    /**
     * 7. Simplified string with courseId, courseName, credits, and departmentName.
     */
    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "null";
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + deptName + '\'' +
                '}';
    }

    /**
     * 8. Full toString with courseId, courseName, credits, departmentName, assignments,
     * simplified registeredStudents, and whether assignment weights are valid.
     */
    @Override
    public String toString() {
        String deptName = (department != null) ? department.getDepartmentName() : "null";

        String studentsStr = "[";
        for (int i = 0; i < registeredStudents.size(); i++) {
            studentsStr += registeredStudents.get(i).toSimplifiedString();
            if (i < registeredStudents.size() - 1) {
                studentsStr += ", ";
            }
        }
        studentsStr += "]";

        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + deptName + '\'' +
                ", assignments=" + assignments +
                ", registeredStudents=" + studentsStr +
                ", isAssignmentWeightValid=" + isAssignmentWeightValid() +
                '}';
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

}
