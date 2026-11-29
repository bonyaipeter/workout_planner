// service/WorkoutPlan.java
package service;

import domain.Exercise;
import domain.InvalidExerciseException;
import domain.StrengthExercise;
import strategy.CalorieStrategy;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class WorkoutPlan implements Serializable {
    private String planName;
    private List<Exercise> exercises;

    public WorkoutPlan(String planName) {
        this.planName = planName;
        this.exercises = new ArrayList<>();
    }

    public void addExercise(Exercise exercise) {
        if (exercise == null) {
            throw new InvalidExerciseException("A gyakorlat nem lehet null!");
        }
        exercises.add(exercise);
    }

    public void listExercises() {
        if (exercises.isEmpty()) {
            System.out.println("Az edzésterv még üres.");
            return;
        }
        System.out.println("--- " + planName + " ---");
        for (int i = 0; i < exercises.size(); i++) {
            System.out.println((i + 1) + ". " + exercises.get(i).getDetails());
        }
    }

    // 1. Elsődlegesen: súlyzós gyakorlatok (StrengthExercise) előre
    // 2. Másodlagosan: nehezebb gyakorlatok előre (csökkenő difficulty)
    public void sortByDifficulty() {
        Comparator<Exercise> strengthFirstThenHarder = Comparator
                .comparing((Exercise e) -> !(e instanceof StrengthExercise))
                .thenComparing(Comparator.comparingInt(Exercise::getDifficulty).reversed());

        exercises.sort(strengthFirstThenHarder);
    }

    public double calculateTotalCalories(CalorieStrategy strategy) {
        double total = 0;
        for (Exercise e : exercises) {
            total += strategy.calculateCalories(e);
        }
        return total;
    }

    // Perzisztencia try-with-resources-szal (Szerializáció)
    public void saveToFile(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
            System.out.println("Sikeres mentés a(z) " + filename + " fájlba!");
        } catch (IOException e) {
            System.out.println("Hiba történt a mentés során: " + e.getMessage());
        }
    }

    public static WorkoutPlan loadFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (WorkoutPlan) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Hiba a betöltéskor, új tervet indítunk. (" + e.getMessage() + ")");
            return null;
        }
    }
}
