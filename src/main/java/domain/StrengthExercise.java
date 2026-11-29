// domain/StrengthExercise.java
package domain;

public class StrengthExercise extends Exercise {
    private double weight;
    private int sets;
    private int repsPerSet;

    public StrengthExercise(String name, int difficulty, double weight, int sets, int repsPerSet) {
        super(name, difficulty);
        if (weight < 0) {
            throw new InvalidExerciseException("A súly nem lehet negatív!");
        }
        if (sets <= 0) {
            throw new InvalidExerciseException("A körök (sorozatok) számának 0-nál nagyobbnak kell lennie!");
        }
        if (repsPerSet <= 0) {
            throw new InvalidExerciseException("A körönkénti ismétlések számának 0-nál nagyobbnak kell lennie!");
        }
        this.weight = weight;
        this.sets = sets;
        this.repsPerSet = repsPerSet;
    }

    public double getWeight() { return weight; }
    public int getSets() { return sets; }
    public int getRepsPerSet() { return repsPerSet; }

    public int getTotalReps() {
        return sets * repsPerSet;
    }

    @Override
    public String getDetails() {
        return "Súlyzós gyakorlat: " + getName()
                + " | Súly: " + weight + " kg"
                + " | " + sets + "x" + repsPerSet + " (összesen: " + getTotalReps() + " ism.)"
                + " | Nehézség: " + getDifficulty();
    }
}
