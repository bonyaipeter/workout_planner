// strategy/StandardCalorieStrategy.java
package strategy;

import domain.CardioExercise;
import domain.Exercise;
import domain.StrengthExercise;

public class StandardCalorieStrategy implements CalorieStrategy {
    @Override
    public double calculateCalories(Exercise exercise) {
        if (exercise instanceof StrengthExercise) {
            StrengthExercise s = (StrengthExercise) exercise;
            // Példa formula: súly * összes ismétlés (kör * ismétlés) * 0.05 * nehézségi szorzó
            return s.getWeight() * s.getTotalReps() * 0.01 * s.getDifficulty();
        } else if (exercise instanceof CardioExercise) {
            CardioExercise c = (CardioExercise) exercise;
            // Példa formula: idő (perc) * alap szorzó * nehézségi szorzó
            return c.getDurationMinutes() * 3.5 * (c.getDifficulty() * 0.5);
        }
        return 0.0;
    }
}
