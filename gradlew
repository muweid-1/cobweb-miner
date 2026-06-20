====================================================
  COBWEB MINER - Fabric 1.21.1 Mod
====================================================

VORAUSSETZUNGEN:
  - Java JDK 21 (https://adoptium.net)
  - Internetverbindung (Gradle laedt Minecraft-Dateien)

KOMPILIEREN (einmalig, dauert 2-5 Minuten):
  Windows:  gradlew.bat build
  Linux/Mac: ./gradlew build

Die fertige JAR-Datei findest du dann unter:
  build/libs/cobweb-miner-1.0.0.jar

INSTALLIEREN:
  Kopiere die JAR in deinen .minecraft/mods/ Ordner.
  Du brauchst Fabric Loader + Fabric API fuer 1.21.1.

BEDIENUNG:
  Taste [J] druecken - Mod AN/AUS schalten
  (Taste aenderbar in Einstellungen -> Tastenbelegung)

WIE ES FUNKTIONIERT:
  - Scannt alle geladenen Chunks (ca. 6 Chunks Radius) nach Spinnweben
  - Laeuft automatisch zum naechsten Spinnweb hin
  - Baut es ab wenn nah genug
  - Geht dann zum naechsten
  - Sucht alle 20 Ticks (1x pro Sekunde) neu

TIPP:
  Mit OptiFine/Sodium kannst du die Renderweite erhoehen
  damit der Mod weiter suchen kann.

====================================================
