// domain/CardioExercise.java
package domain;

public class CardioExercise extends Exercise {
    private int durationMinutes;
    private double distanceKm;

    public CardioExercise(String name, int difficulty, int durationMinutes, double distanceKm) {
        super(name, difficulty);
        if (durationMinutes <= 0 || distanceKm < 0) {
            throw new InvalidExerciseException("Az időtartam pozitív kell legyen, a távolság nem lehet negatív!");
        }
        this.durationMinutes = durationMinutes;
        this.distanceKm = distanceKm;
    }

    public int getDurationMinutes() { return durationMinutes; }
    public double getDistanceKm() { return distanceKm; }

    @Override
    public String getDetails() {
        return "Kardió gyakorlat: " + getName() + " | Idő: " + durationMinutes + " perc | Táv: " + distanceKm + " km | Nehézség: " + getDifficulty();
    }
}
