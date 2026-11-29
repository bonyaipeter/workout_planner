# workout_planner
Edzésterv-kezelő

Konzolos Java alkalmazás egyéni edzéstervek összeállításához, kezeléséhez, kalóriaszámításához és fájlba mentéséhez, objektumorientált tervezési elvek és tervezési minták alkalmazásával.

1. Problémaállapot

Felhasználók: Amatőr sportolók, edzőterembe járók és személyi edzők.

Cél: A felhasználók strukturáltan szeretnék nyilvántartani a különböző típusú gyakorlataikat (súlyzós és kardió edzések), kiszámítani az edzés során elégetett becsült kalóriamennyiséget, logikusan rendezni a gyakorlatokat, valamint megőrizni az edzéstervüket a program bezárása után is.

Megoldott probléma: A program kiváltja a széttagolt jegyzetelést és táblázatkezelést egy olyan típusbiztos, validált konzolos alkalmazással, amely megakadályozza a hibás adatok (pl. negatív súly vagy 0 ismétlésszám) bevitelét, és automatikusan sorba rendezi az edzésblokkokat.

2. Előfeltételek

Java Development Kit: Java 17 vagy újabb

Build eszköz: Apache Maven 3.8+

Git (a forráskód klónozásához)

3. Build és futtatási parancsok

A projekt tiszta letöltés után az alábbi Maven parancsokkal fordítható és futtatható:

Projekt fordítása és csomagolása

mvn clean compile


Alkalmazás indítása

mvn exec:java -Dexec.mainClass="Main"

4. Példa használat

Az alkalmazás elindítása után egy interaktív konzolos menü fogadja a felhasználót:

Edzésterv kezelő
1. Edzésterv megtekintése
2. Súlyzós gyakorlat hozzáadása
3. Kardió gyakorlat hozzáadása
4. Gyakorlatok rendezése nehézség szerint
5. Összesített kalória számítása (Strategy)
6. Mentés fájlba
7. Kilépés
Válassz opciót: 2
Név: Fekvenyomás
Nehézség (1-5): 4
Súly (kg): 60
Körök (sorozatok) száma: 4
Ismétlések száma körönként: 10
Súlyzós gyakorlat hozzáadva!

Válassz opciót: 1
--- Heti Alap Edzésterv ---
1. Súlyzós gyakorlat: Fekvenyomás | Súly: 60.0 kg | 4x10 (összesen: 40 ism.) | Nehézség: 4

Válassz opciót: 5
Becsült elégetett kalória összesen: 96.0 kcal


5. Megvalósított technikai követelmények

Egységbezárás: Minden domain osztály adattagja private, az objektumok érvényes állapotát a konstruktorok garantálják, az elérés getter metódusokon keresztül történik.

Absztrakció: Az Exercise absztrakt ősosztály egységes szerződést (getDetails()) határoz meg a különböző edzéstípusok számára.

Öröklődés és polimorfizmus: A StrengthExercise és CardioExercise osztályok az Exercise osztályból származnak, és futásidőben eltérően viselkedő getDetails() implementációt nyújtanak.

Kapcsolatok (Relationships): A WorkoutPlan osztály aggregációval tárolja a különböző Exercise példányokat (1..* multiplicitás).

Kollekciók és rendezés: A gyakorlatok ArrayList<Exercise> kollekcióban tárolódnak; a rendezés Comparable<Exercise> és összetett Comparator (elsőként súlyzós gyakorlatok, azon belül csökkenő nehézségi sorrend) segítségével valósul meg.

Kivételkezelés: Az egyedi InvalidExerciseException ellenőrzi az üzleti szabályokat (pl. név nem lehet üres, nehézség 1–5 között, pozitív sorozat- és ismétlésszám).

Perzisztencia: A WorkoutPlan és elemei Java szerializációval (ObjectOutputStream / ObjectInputStream) és try-with-resources blokkal menthetők és tölthetők vissza (workout_data.ser).

6. Alkalmazott tervezési minta: Strategy (Stratégia)

Választott minta: Strategy Pattern

Részt vevő osztályok és interfészek:

strategy.CalorieStrategy (Strategy interfész)

strategy.StandardCalorieStrategy (ConcreteStrategy – alapértelmezett kalóriaszámítási algoritmus)

service.WorkoutPlan (Context – a calculateTotalCalories(CalorieStrategy) metóduson keresztül használja a stratégiát)

Tervezési probléma és előny: A különböző edzésformák kalóriaigénye eltérő képletekkel (pl. súly- és ismétlésalapú, időtartam-alapú) határozható meg. A Strategy minta leválasztja a számítási logikát a WorkoutPlan osztályról, így új kalóriaszámítási módok a meglévő edzésterv-kezelő kód módosítása nélkül (Open/Closed elv) adhatók a rendszerhez.

7. Főbb tervezési döntések és ismert korlátok

Tervezési döntések

A program rétegzett csomagstruktúrát (domain, strategy, service, Main) használ a könnyű tesztelhetőség és karbantarthatóság érdekében.

A rendezési logika üzleti szabályként mindig a súlyzós gyakorlatokat helyezi előre a kardió gyakorlatokkal szemben, és csökkenő nehézség szerint rendezi őket.

Ismert korlátok

Jelenlegi verzióban egyszerre egy alapértelmezett edzéstervet kezel a rendszer, nincs több felhasználói profil vagy több párhuzamos edzésterv közötti váltás.

A perzisztencia bináris Java szerializációt használ, amely az osztálystruktúra módosulásakor nem kompatibilis a korábban mentett .ser fájlokkal.

A felhasználói felület kizárólag konzolos (CLI) módban érhető el.

8. Készítő(k)

Bonyai Péter – Fejlesztés, tervezés és dokumentáció
