import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

import static org.junit.jupiter.api.Assertions.*;

/*
1. Checks if the postal code is valid
2. Checks if the postal code is invalid
3. Checks the department names
4. Checks the title case conversion
5. Checks if the assignment average calculations are valid
6. Checks the valid assignments weights
7. Checks the invalid assignments weights
8. Checks course registration and course withdrawals
9. Checks if the randomly generated scores are between 0 and 100
10. Checks if the student weighted average calculations are valid
 */

public class MainTest {
    @Test
    void testValidPostalCode() {
        Assertions.assertTrue(Address.isPostalCodeValid("A1B2C3"));
        Assertions.assertTrue(Address.isPostalCodeValid("a1b2c3"));
    }

    @Test
    void testInvalidPostalCode() {
        Assertions.assertFalse(Address.isPostalCodeValid("123456"));
        Assertions.assertFalse(Address.isPostalCodeValid("ABC123"));
        Assertions.assertFalse(Address.isPostalCodeValid(null));
    }

    @Test
    void testDepartmentName() {
        Assertions.assertTrue(Department.isDepartmentNameValid("Computer Science"));
        Assertions.assertFalse(Department.isDepartmentNameValid("Computer123"));
    }

    @Test
    void testTitleCase() {
        Assertions.assertEquals("Computer Science And Math", Util.toTitleCase("computer science and math"));
    }

    @Test
    void testAssignmentAverage() {
        Assignment assignment = new Assignment();
        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);

        assertEquals(90.0, assignment.calcAssignmentAvg(), 0.001);
    }

    @Test
    void testAssignmentWeights() {
        Department department = new Department("Science");
        Course course = new Course();
        course.addAssignments("Exam1", 40);
        course.addAssignments("Exam2", 60);

        assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    void testInvalidAssignmentWeights() {
        Department department = new Department("Science");
        Course course = new Course();
        course.addAssignments("Exam1", 40);
        course.addAssignments("Exam2", 40);

        assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    void testRegisterAndDropCourse() {
        Department department = new Department("Science");
        Student student = new Student("Kyle Smith", Student.Gender.MALE, null, department);
        Course course = new Course();
        course.addAssignments("Exam", 100);

        assertTrue(student.registerCourse(course));
        assertTrue(student.getRegisteredCourses().contains(course));
        assertFalse(student.registerCourse(course));
        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertTrue(student.dropCourse(course));
        assertFalse(course.getRegisteredStudents().contains(student));
        assertFalse(student.dropCourse(course));
    }

    @Test
    void testRandomScore() {
        Assignment at1 = new Assignment();
        at1.getScores().add(null);
        at1.generateRandomScore();
        int score = at1.getScores().get(0);

        assertTrue(score >= 0 && score <= 100);
    }

    @Test
    void testStudentAverage() {
        Department d1 = new Department("Science");
        Course c1 = new Course();
        Student s1 = new Student("Kyle Smith", Student.Gender.MALE, null, d1);
        c1.addAssignments("Exam1", 50);
        c1.addAssignments("Exam2", 50);
        s1.registerCourse(c1);
        c1.getAssignments().get(0).getScores().set(0, 80);
        c1.getAssignments().get(1).getScores().set(0, 90);

        assertEquals(85, c1.calcStudentsAverage()[0]);
    }
}