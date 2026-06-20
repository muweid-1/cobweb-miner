====================================================
  COBWEB MINER - GitHub Actions Build Anleitung
====================================================

EINMALIGE EINRICHTUNG:

1. Gehe zu https://github.com und erstelle ein kostenloses Konto
   (falls noch keines vorhanden)

2. Klicke auf "+ New repository"
   - Name: cobweb-miner (oder beliebig)
   - Visibility: Private oder Public (egal)
   - Klicke "Create repository"

3. Lade die Dateien hoch:
   - Klicke auf "uploading an existing file"
   - Ziehe ALLE Dateien aus dem entpackten ZIP-Ordner rein
   - Wichtig: Auch den .github Ordner mit hochladen!
   - Klicke "Commit changes"

4. GitHub startet den Build automatisch!
   - Gehe zu deinem Repository -> Tab "Actions"
   - Du siehst den laufenden Build (gelber Kreis)
   - Nach ca. 3-5 Minuten wird er grueen

5. JAR herunterladen:
   - Klicke auf den fertigen Build (gruener Haken)
   - Scrolle unten zu "Artifacts"
   - Klicke auf "cobweb-miner-jar" -> ZIP wird heruntergeladen
   - ZIP entpacken -> cobweb-miner-1.0.0.jar ist deine fertige JAR!

6. Installieren:
   - JAR in .minecraft/mods/ kopieren
   - Fabric Loader + Fabric API fuer 1.21.1 benoetigt

NACH JEDER AENDERUNG:
   Einfach die geaenderten Dateien erneut hochladen ->
   GitHub baut automatisch eine neue JAR!

====================================================
