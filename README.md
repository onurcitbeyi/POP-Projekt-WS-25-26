# Projektarbeit Java – Rennpositionsverwaltung

## Beschreibung
Dieses Projekt ist eine Java-Anwendung mit grafischer Benutzeroberfläche (Swing),
die Rennpositionen verwaltet und auswertet. Die Fachlogik wird durch JUnit-Tests abgesichert.

## Projektstruktur
-> Branch "main"
  Position.java - Main, öffnet das GUI und initsialisiert alle Methoden
  PositionForm.form - Mttels IntelliJ erstellte Swing Klasse, verantwortlich für die Darstellung der Daten und GUI
  Rennposition.java - enthält alle Objekte und dient zur Verarbeitung dieser Daten
  README.md - Beschreibung des Projekts
-> Branch "master"
  Projekt/RennpositionenTest.java - JUnit Test der die Berechnung der Methode "differenz()" prüft.
  
## Tests
Die Testklassen befinden sich im Branch "master" und prüfen eine der angewandten Methoden.
