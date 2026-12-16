import org.example.Address;
import org.example.Address.Province;
import org.example.Assignment;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.example.Student.Gender;
import org.example.Util;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    void testIsPostalCodeValid_ValidUpperCase() {
        String input = "A1B2C3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_ValidLowerCase() {
        String input = "h4r1x9";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_InvalidFormat() {
        String input = "123456";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_InvalidLength() {
        String input = "A1B2C";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_LettersAndSpaces() {
        String input = "Computer Science";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_ContainsNumbers() {
        String input = "Math 101";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_NullInput() {
        String input = null;
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_LowerCase() {
        String input = "yi wang";
        String expected = "Yi Wang";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_UpperCase() {
        String input = "COMPUTER SCIENCE AND MATH";
        String expected = "Computer Science And Math";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_SingleWord() {
        String input = "hELLO";
        String expected = "Hello";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }


    @Test
    void testRegisterCourse_NewCourse() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(10, "Main St", "Montreal", Province.QC, "H3G1M8");
        Student student = new Student("Ethan Collins", Gender.MALE, addr, dept);
        Course course = new Course("Programming 1", 3.0, dept);

        boolean expected = true;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterCourse_AlreadyRegistered() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(10, "Main St", "Montreal", Province.QC, "H3G1M8");
        Student student = new Student("Ethan Collins", Gender.MALE, addr, dept);
        Course course = new Course("Programming 1", 3.0, dept);
        student.registerCourse(course);

        boolean expected = false;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_RegisteredCourse() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(10, "Main St", "Montreal", Province.QC, "H3G1M8");
        Student student = new Student("Ava Harrington", Gender.FEMALE, addr, dept);
        Course course = new Course("Programming 1", 3.0, dept);
        student.registerCourse(course);

        boolean expected = true;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_NotRegistered() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(10, "Main St", "Montreal", Province.QC, "H3G1M8");
        Student student = new Student("Ava Harrington", Gender.FEMALE, addr, dept);
        Course course = new Course("Programming 1", 3.0, dept);

        boolean expected = false;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_NormalScores() {
        Assignment assignment = new Assignment("Quiz 1", 20);
        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);

        double expected = 90.0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_EmptyScores() {
        Assignment assignment = new Assignment("Quiz 1", 20);

        double expected = 0.0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_Equals100() {
        Department dept = new Department("Math");
        Course course = new Course("Calculus", 3.0, dept);
        course.addAssignment("Midterm", 40);
        course.addAssignment("Final", 60);

        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_NotEquals100() {
        Department dept = new Department("Math");
        Course course = new Course("Calculus", 3.0, dept);
        course.addAssignment("Midterm", 40);
        course.addAssignment("Final", 50);

        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCourseRegisterStudent_NewStudent() {
        Department dept = new Department("Math");
        Address addr = new Address(20, "Sherbrooke", "Montreal", Province.QC, "H2X1C4");
        Student student = new Student("Lucas Bennett", Gender.MALE, addr, dept);
        Course course = new Course("Calculus", 3.0, dept);

        boolean expected = true;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCourseRegisterStudent_DuplicateStudent() {
        Department dept = new Department("Math");
        Address addr = new Address(20, "Sherbrooke", "Montreal", Province.QC, "H2X1C4");
        Student student = new Student("Lucas Bennett", Gender.MALE, addr, dept);
        Course course = new Course("Calculus", 3.0, dept);
        course.registerStudent(student);

        boolean expected = false;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_TwoStudents() {
        Department dept = new Department("Math");
        Address addr = new Address(20, "Sherbrooke", "Montreal", Province.QC, "H2X1C4");
        Student s1 = new Student("Lucas Bennett", Gender.MALE, addr, dept);
        Student s2 = new Student("Maya Sinclair", Gender.FEMALE, addr, dept);

        Course course = new Course("Calculus", 3.0, dept);
        course.addAssignment("Midterm", 40);
        course.addAssignment("Final", 60);

        course.registerStudent(s1);
        course.registerStudent(s2);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        course.getAssignments().get(0).getScores().set(1, 70);
        course.getAssignments().get(1).getScores().set(1, 80);

        int[] expected = {86, 76};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_NoStudents() {
        Department dept = new Department("Math");
        Course course = new Course("Calculus", 3.0, dept);
        course.addAssignment("Final", 100);

        int[] expected = {};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }
}
