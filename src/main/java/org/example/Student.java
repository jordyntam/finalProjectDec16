package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 0;

    public enum Gender {
        MALE, FEMALE
    }

    /**
     * Registers the student in a course if they aren't already registered
     * @param course The course to register
     * @return Returns true if registration is successful, returns false otherwise
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }
        course.registerStudent(this);
        return true;
    }

    /**
     * Removes the course from the student's registered courses and removes the student from the list, including scores
     * @param course The dropped course
     * @return Returns true if the course is dropped, returns false otherwise
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        int idx = course.getRegisteredStudents().indexOf(this);
        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(idx);
        }
        course.getFinalScores().remove(idx);
        return true;
    }

    /**
     * Creates a student with an automatically generated ID and an empty list of registered courses.
     * @param studentName The student's name
     * @param gender The student's gender
     * @param address The student's address
     * @param department The student's department
     */
    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Sets the student name and converts it to title case.
     * @param studentName The student name.
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Returns the student ID, name and department name.
     * @return Returns the string of the student
     */
    public String toSimplifiedString() {
        return studentId + " " + studentName + " " + department.getDepartmentName();
    }

    /**
     * Converts a student to a string that contains the 'student ID', the 'student name', the 'gender', the 'address',
     * the 'department' and the 'registered courses' (only the 'course ID', the 'course name' and the the 'department name'.
     * @return Returns the string of the student
     */
    @Override
    public String toString() {
        String result = "Student ID: " + studentId
                + "\nStudent Name: " + studentName
                + "\nGender: " + gender
                + "\nAddress: " + address
                + "\nDepartment: " + department
                + "\nRegistered Courses:\n";
        for (Course course : registeredCourses) {
            result += course.getCourseId() + " "
                    + course.getCourseName() + " "
                    + course.getDepartment().getDepartmentName()
                    + "\n";
        }
        return result;
    }
}
