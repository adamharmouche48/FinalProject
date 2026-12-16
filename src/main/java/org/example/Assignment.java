package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@Setter
@EqualsAndHashCode
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    private static int nextId = 1;

    /**
     * Constructor with assignmentName and weight.
     * Automatically generates assignmentId (e.g., A01) and initializes scores as an empty ArrayList.
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId);
        nextId++;
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average score for the assignment.
     * Ignores null scores so it doesn't crash before scores are generated.
     */
    public double calcAssignmentAvg() {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }

        double sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return sum / count;
    }

    /**
     * Generates random scores for all students currently in the scores list
     * based on the weighted probability brackets.
     */
    public void generateRandomScore() {
        Random rand = new Random();

        for (int i = 0; i < scores.size(); i++) {
            // Generate a random number in range [0, 10]
            int bracket = rand.nextInt(11);
            int randomScore;

            if (bracket == 0) {
                // Range [0, 60) -> 0 to 59
                randomScore = rand.nextInt(60);
            } else if (bracket == 1 || bracket == 2) {
                // Range [60, 70) -> 60 to 69
                randomScore = 60 + rand.nextInt(10);
            } else if (bracket == 3 || bracket == 4) {
                // Range [70, 80) -> 70 to 79
                randomScore = 70 + rand.nextInt(10);
            } else if (bracket >= 5 && bracket <= 8) {
                // Range [80, 90) -> 80 to 89
                randomScore = 80 + rand.nextInt(10);
            } else {
                // bracket is 9 or 10 -> Range [90, 100] -> 90 to 100 (inclusive!)
                randomScore = 90 + rand.nextInt(11);
            }

            // Replace the null (or old score) at index i with the new randomScore
            scores.set(i, randomScore);
        }
    }

    /**
     * Generates a string to represent an assignment with assignmentId, assignmentName, and weight.
     */
    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }
}

