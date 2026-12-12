package org.example;

public class Main {
    static void main() {
        Department department = new Department("computer science");

        Address a1 = new Address(123, "Main Street", "Montreal", Address.Province.QC, "H1A2B3");
        Address a2 = new Address(456, "Second Street", "Montreal", Address.Province.QC, "H2A3B4");
        Address a3 = new Address(789, "Church Street", "Montreal", Address.Province.QC, "H3A4B5");

        Student s1 = new Student("ethan collins", Student.Gender.MALE, a1, department);
        Student s2 = new Student("lucas bennett", Student.Gender.MALE, a2, department);
        Student s3 = new Student("ava harrington", Student.Gender.FEMALE, a3, department);

        Course course = new Course();
        course.setCourseName("programming 1");
        course.setCredits(3);
        course.setDepartment(department);
        course.setCourseId("C-D00-01");

        s1.registerCourse(course);
        s2.registerCourse(course);
        s3.registerCourse(course);

        course.addAssignments("Assignment01", 10);
        course.addAssignments("Assignment02", 10);
        course.addAssignments("Assignment03", 20);
        course.addAssignments("Exam01", 30);
        course.addAssignments("Exam02", 30);

        System.out.println("Weight valid: " + course.isAssignmentWeightValid());

        course.generateScores();
        course.displayScores();
    }
}