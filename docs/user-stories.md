# User Stories – Edzésterv-kezelő (Workout Planner)

- **US-01 – Súlyzós gyakorlat felvétele**  
  *Mint* sportoló, *szeretnék* súlyzós gyakorlatot (név, nehézség 1–5, súly, körök száma, körönkénti ismétlésszám) felvenni az edzéstervembe, *hogy* nyomon követhessem az erősítő edzéseimet.

- **US-02 – Kardió gyakorlat felvétele**  
  *Mint* sportoló, *szeretnék* kardió gyakorlatot (név, nehézség 1–5, időtartam percben, távolság km-ben) felvenni az edzéstervembe, *hogy* az állóképességi edzéseim is szerepeljenek a tervben.

- **US-03 – Hibás adatok kiszűrése**  
  *Mint* felhasználó, *szeretném*, hogy érvénytelen bemenet (pl. negatív súly, nulla vagy negatív ismétlés/időtartam, 1–5-ön kívüli nehézség, üres név) esetén a program egyértelmű hibajelzéssel megállítsa a hibás objektum létrehozását, *hogy* ne kerüljön hibás adat az edzéstervembe.

- **US-04 – Gyakorlatok rendezése**  
  *Mint* sportoló, *szeretném* rendezni a gyakorlataimat úgy, hogy a súlyzós gyakorlatok kerüljenek előre, azon belül pedig a nehezebb gyakorlatok előzzék meg a könnyebbeket, *hogy* átláthatóbb edzéssorrendet kapjak.

- **US-05 – Becsült kalóriaégetés számítása**  
  *Mint* sportoló, *szeretném* kiszámítani az edzéstervem becsült összkalória-értékét (a kiválasztott `CalorieStrategy` alapján), *hogy* felmérhessem az edzés várható terhelését.

- **US-06 – Edzésterv mentése és visszatöltése**  
  *Mint* felhasználó, *szeretném* elmenteni az edzéstervemet fájlba és a következő indításkor visszatölteni, *hogy* a munkám ne vesszen el a program bezárásakor.
