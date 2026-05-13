# SpaceShip Game

Egy klasszikus arcade-stílusú lövölde-játék, amely Java Swing-ben készült. Navigálj végig az aszteroidamezőn, semmisítsd meg az ellenséges objektumokat, és próbálj minél magasabb pontszámot elérni.

*(Készült a Budapesti Műszaki és Gazdaságtudományi Egyetem - A programozás alapjai 3 tantárgy nagyházi feladataként.)*

## Játék
<img width="1495" height="989" alt="image" src="https://github.com/user-attachments/assets/5ce2da02-e337-44ce-ba81-58474af97bd4" />


## Funkciók

- **Dinamikus Gameplay**: Kerüld el és semmisítsd meg a különböző méretű aszteroidákat
- **Pontozási Rendszer**: Állandó statisztikai nyilvántartás a legjobb eredmények tárolásához
- **Főmenü**: Felhasználóbarát felület a játék indításához vagy statisztikák megtekintéséhez
- **Ütközésdetektálás**: Valós idejű hitbox ütközésvizsgálat
- **Játékállapot-kezelés**: Zökkenőmentes menü- és statisztikanavigáció

## Játékmechanika

- **Játékos**: Irányítsd az űrhajót billentyűzettel
- **Aszteroidák**: Különböző aszteroidák jelennek meg a képernyő tetejéről, eltérő sebességgel érkeznek
- **Lövedékek**: Semmisítsd meg az aszteroidákat lövedékek lövésével
- **Egészség-rendszer**: A játék véget ér, ha megütnek egy aszteroida
- **Pontszám-rendszer**: Pontokat kapsz az aszteroidák megsemmisítéséért; a nagyobb aszteroidák több pontot adnak
- **Statisztika Menü**: Tekintsd meg az előző játékaid pontszámait és teljesítményadatait

## Vezérlés

| Billentyű | Funkció |
|-----------|---------|
| **W** | Felfelé mozgás |
| **A** | Balra mozgás |
| **S** | Lefelé mozgás |
| **D** | Jobbra mozgás |
| **Szóköz** | Lövés |
| **ESC** | Vissza a menübe |

## Rendszerkövetelmények

- Java 8 vagy újabb verzió
- 50+ MB szabad hely
- Operációs rendszer: Windows, macOS vagy Linux

## Fordítás és Futtatás

### Fordítás
```bash
javac -d bin src/game/*.java
```

### Futtatás
```bash
java -cp bin game.App
```

### Tesztek futtatása
```bash
javac -cp bin:src -d bin src/tests/*.java
java -cp bin tests.TestRunner
```

## Projekt Szerkezet

```
src/
├── game/
│   ├── App.java              # Belépési pont
│   ├── Game.java             # Fő játékhurok
│   ├── Player.java           # Játékos űrhajó
│   ├── Asteroid.java         # Aszteroida objektumok
│   ├── Bullet.java           # Lövedék projektilok
│   ├── Menu.java             # Főmenü felület
│   ├── StatisticsMenu.java   # Statisztikák megjelenítése
│   ├── Statistic.java        # Pontszám nyilvántartás
│   ├── KeyChecker.java       # Billentyűzet-kezelés
│   └── Coordinates.java      # Pozíciókezelés
└── tests/
    ├── GameTest.java         # Játéklogika tesztek
    ├── MenuTest.java         # Menü tesztek
    ├── StatisticTest.java    # Statisztika tesztek
    └── TestRunner.java       # Teszt futó
images/
├── Background.png            # Játék háttér
├── SpaceShip.png            # Játékos sprite
└── Asteroid.png             # Aszteroida sprite
```

## Tesztelés

A projekt átfogó egységteszteket tartalmaz az alapvető funkciókhoz:
- Játékmechanika validálása
- Menü interakciók
- Statisztika nyilvántartás
- Aszteroida és lövedék viselkedés

## Szerző

A programozás alapjai 3 tantárgy nagyházi feladataként készült.

## Licenc

Ez a projekt oktatási célokra szól, és kiegészítés nélkül használható.
