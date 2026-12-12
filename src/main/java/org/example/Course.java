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
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments = new ArrayList<>();
    private List<Student> registeredStudents = new ArrayList<>();
    private List<Integer> finalScores = new ArrayList<>();
    private static int nextId = 1;

    /**
     * Checks if the sum of weights of all assignments of that course equals to 100%.
     * @return Returns the sum of weights of all assignments are equal to 100%
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;
        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }
        return sum == 100;
    }

    /**
     * Adds a student to the student list of the course and adds a new 'null' element to each assignment of this course.
     * Adds a new 'null' element for the 'final scores'.
     * @param student The new student on the student list
     * @return Returns the new student, a null to each assignment and a null for the final scores
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);
        return true;
    }

    /**
     * Calculates the weighted average score of a student.
     * @return Returns the average score of a student
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    sum += score * assignment.getWeight() / 100;
                }
            }
            averages[i] = (int) Math.round(sum);
        }
        return averages;
    }

    /**
     * Adds a new assignment to the course that always returns true.
     * @param assignmentName The assignment name
     * @param weight The weight of the assignment
     * @return Returns a new assignment that's always true
     */
    public boolean addAssignments(String assignmentName, double weight) {
        Assignment assignment = new Assignment();
        assignment.setAssignmentName(assignmentName);
        assignment.setWeight(weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    /**
     * Generates random scores for each assignment and student.
     * Calculates the final score for each student.
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
        finalScores.clear();
        for (int average : calcStudentsAverage()) {
            finalScores.add(average);
        }
    }

    /**
     * Displays the scores of the course in a table, with the assignment averages, exam averages, final scores and student weighted average
     */
    public void displayScores() {
        System.out.println("Course: " + courseName + " (" + courseId + ")");
        System.out.printf("%-20s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s\n", "Final Score");
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                System.out.printf("%15s", assignment.getScores().get(i));
            }
            System.out.printf("%15s\n", finalScores.get(i));
        }
        System.out.printf("%-20s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15.0f", assignment.calcAssignmentAvg());
        }
        System.out.println();
    }

    /**
     * Converts a course to a simple string with only the 'courseId', the 'courseName', the 'credits' and the 'departmentName'
     * @return Returns a string containing the course information
     */
    public String toSimplifiedString() {
        return courseId + " " + courseName + " " + credits + " " + department.getDepartmentName();
    }

    /**
     * Converts a course to a string with only the 'courseId', the 'courseName', the 'credits', the 'departmentName',
     * the 'assignments', the 'registeredStudents' and a line to show if the current 'isAssignmentWeightValid'
     * is valid or not.
     * @return Returns a string that represents a course
     */
    @Override
    public String toString() {
        String result =
                "Course ID: " + courseId
                + "\nCourse Name: " + courseName
                + "\nCredits: " + credits
                + "\nDepartment: " + department.getDepartmentName()
                + "\nAssignments:\n";
        for (Assignment assignment : assignments) {
            result += assignment.toString() + "\n";
        }
        result += "Registered Students:\n";
        for (Student student : registeredStudents) {
            result += student.toSimplifiedString() + "\n";
        }
        result += "Assignment weights valid: " + isAssignmentWeightValid();
        return result;
    }

    /**
     * Sets the course name and converts it to title case.
     * @param courseName The course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }
}