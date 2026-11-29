import domain.CardioExercise;
import domain.InvalidExerciseException;
import domain.StrengthExercise;
import service.WorkoutPlan;
import strategy.StandardCalorieStrategy;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WorkoutPlan plan = WorkoutPlan.loadFromFile("workout_data.ser");
        if (plan == null) {
            plan = new WorkoutPlan("Heti Alap Edzésterv");
        }

        StandardCalorieStrategy calorieStrategy = new StandardCalorieStrategy();

        while (true) {
            System.out.println("\nEdzésterv kezelő");
            System.out.println("1. Edzésterv megtekintése");
            System.out.println("2. Súlyzós gyakorlat hozzáadása");
            System.out.println("3. Kardió gyakorlat hozzáadása");
            System.out.println("4. Gyakorlatok rendezése nehézség szerint");
            System.out.println("5. Összesített kalória számítása (Strategy)");
            System.out.println("6. Mentés fájlba");
            System.out.println("7. Kilépés");
            System.out.print("Válassz opciót: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Kérlek számot adj meg!");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        plan.listExercises();
                        break;
                    case 2:
                        System.out.print("Név: ");
                        String sName = scanner.nextLine();
                        System.out.print("Nehézség (1-5): ");
                        int sDiff = Integer.parseInt(scanner.nextLine());
                        System.out.print("Súly (kg): ");
                        double weight = Double.parseDouble(scanner.nextLine());
                        System.out.print("Sorozatok száma: ");
                        int sets = Integer.parseInt(scanner.nextLine());
                        System.out.print("Ismétlések száma körönként: ");
                        int repsPerSet = Integer.parseInt(scanner.nextLine());

                        plan.addExercise(new StrengthExercise(sName, sDiff, weight, sets, repsPerSet));
                        System.out.println("Súlyzós gyakorlat hozzáadva!");
                        break;
                    case 3:
                        System.out.print("Név: ");
                        String cName = scanner.nextLine();
                        System.out.print("Nehézség (1-5): ");
                        int cDiff = Integer.parseInt(scanner.nextLine());
                        System.out.print("Időtartam (perc): ");
                        int duration = Integer.parseInt(scanner.nextLine());
                        System.out.print("Távolság (km): ");
                        double distance = Double.parseDouble(scanner.nextLine());

                        plan.addExercise(new CardioExercise(cName, cDiff, duration, distance));
                        System.out.println("Kardió gyakorlat hozzáadva!");
                        break;
                    case 4:
                        plan.sortByDifficulty();
                        System.out.println("Gyakorlatok rendezve nehézség szerint.");
                        plan.listExercises();
                        break;
                    case 5:
                        double totalCal = plan.calculateTotalCalories(calorieStrategy);
                        System.out.printf("Becsült elégetett kalória összesen: %.1f kcal%n", totalCal);
                        break;
                    case 6:
                        plan.saveToFile("workout_data.ser");
                        break;
                    case 7:
                        System.out.println("Kilépés... Viszlát!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Ismeretlen opció!");
                }
            } catch (InvalidExerciseException e) {
                System.out.println("[Hiba]: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("[Hiba]: Érvénytelen számformátum!");
            }
        }
    }
}
