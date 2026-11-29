// domain/Exercise.java
package domain;

import java.io.Serializable;

public abstract class Exercise implements Serializable, Comparable<Exercise> {
    private String name;
    private int difficulty; // 1-től 5-ig

    public Exercise(String name, int difficulty) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidExerciseException("A gyakorlat neve nem lehet üres!");
        }
        if (difficulty < 1 || difficulty > 5) {
            throw new InvalidExerciseException("A nehézségi szintnek 1 és 5 között kell lennie!");
        }
        this.name = name;
        this.difficulty = difficulty;
    }

    public String getName() { return name; }
    public int getDifficulty() { return difficulty; }

    // Polimorf metódus
    public abstract String getDetails();

    @Override
    public int compareTo(Exercise other) {
        // Alapértelmezett rendezés nehézség szerint
        return Integer.compare(this.difficulty, other.difficulty);
    }
}
