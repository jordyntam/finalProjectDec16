package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@Setter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores = new ArrayList<>();
    private static int nextId = 0;

    /**
     * Calculates the average score for the assignment.
     * @return Returns the average score for the assignment
     */
    public double calcAssignmentAvg() {
        double sum = 0;
        int count = 0;

        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) != null) {
                sum += scores.get(i);
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    /**
     * Generates random scores for all students in an assignment.
     */
    public void generateRandomScore() {
        Random random = new Random();
        for (int i = 0; i < scores.size(); i++) {
            int num = random.nextInt(11);
            int score;
            if (num == 0) {
                score = random.nextInt(60);
            } else if (num <= 2) {
                score = random.nextInt(10) + 60;
            } else if (num <= 4) {
                score = random.nextInt(10) + 70;
            } else if (num <= 8) {
                score = random.nextInt(10) + 80;
            } else {
                score = random.nextInt(11) + 90;
            }
            scores.set(i, score);
        }
    }

    /**
     * Generates a string to represent an assignment, with 'assignmentId', 'assignmentName' and 'weight'
     * @return Returns a string that represents an assignment
     */
    public String toString() {
        return assignmentId + " " + assignmentName + " " + weight;
    }
}
