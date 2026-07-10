# FocusLog - Web-App zur Verwaltung von Lernzielen und Aufgaben
FocusLog ist eine moderne Web-Anwendung für Auszubildende zur Strukturierung, Verwaltung und Analyse von Lernzielen, zugehörigen Aufgaben und dem persönlichen Lernfortschritt. Das Projekt verbindet ein robustes Java Spring Boot Backend mit einer responsiven, modernen Benutzeroberfläche in reinem HTML, CSS und JavaScript (Vanilla UI).
---
## 🎯 Hauptfunktionen
1. **Login & Registrierung:**
   * Sichere Benutzerregistrierung mit Validierung.
   * Passwort-Hashing im Backend über eine leichtgewichtige `BCrypt`-Implementierung.
2. **Dashboard (Hauptseite):**
   * Übersichtskarten mit Echtzeitmetriken (Gesamtziele, offene/erledigte Aufgaben, prozentualer Gesamtfortschritt).
   * Erstellung, Bearbeitung und Löschung von Lernzielen inklusive Zuweisung von Kategorien und Zieldaten.
   * Interaktive Aufgaben-Checkliste mit Prioritätsstufen (High, Medium, Low).
   * Automatische Kaskadierung (beim Löschen eines Ziels werden alle zugehörigen Aufgaben gelöscht).
3. **Statistiken & Berichte:**
   * Radialer Fortschritts-Gauge (visuelles Kreischart).
   * Wöchentliche Aktivitätsbalken basierend auf erledigten Aufgaben.
   * Auswertungstabelle aller Ziele mit Status-Badges (Gut, Mittel, Kritisch).
   * Realtime-Berichtsgenerator: Berechnet Statistiken und speichert diese als Bericht in der Datenbank ab.
---
## 🛠️ Technologien
* **Backend:** Spring Boot 4.1.0, JPA / Hibernate, Lombok, Java 17
* **Datenbank:** MySQL (lokal)
* **Frontend:** HTML5, CSS3 (Modernes SaaS-Design mit Navy-Blue/Weiß/Grün-Palette), Vanilla JavaScript
* **Sicherheit:** BCrypt (jbcrypt 0.4) für Passwortschutz
---
## 🚀 Installation und Start
### 1. Voraussetzungen
* **Java SDK 17** oder höher installiert.
* **Maven** installiert (oder die mitgelieferten Wrapper-Skripte nutzen).
* **MySQL-Server** läuft lokal auf Port `3306`.
### 2. Datenbank vorbereiten
Erstelle eine neue Datenbank in MySQL (z. B. über MySQL Workbench oder das Terminal):
```sql
CREATE DATABASE focuslog_db;
