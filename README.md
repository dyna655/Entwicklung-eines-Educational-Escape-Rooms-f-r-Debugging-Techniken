# Entwicklung-eines-Educational-Escape-Rooms-f-r-Debugging-Techniken

# Ad Astra: Educational Escape Room für Debugging-Techniken

GitHub Seite des Educational Escape Rooms **„Ad Astra“**. Dieser Escape Room wurde im Rahmen einer Bachelorarbeit entwickelt, um Programmieranfängern den Einstieg in systematisches Debugging, Code-Tracing und den Umgang mit IDE-Debbuggern spielerisch näherzubringen.

---

## 1. Online-Version (Escapp)
Wenn du den Escape Room direkt im Browser spielen möchtest, ohne lokal eine eigene Instanz zu installieren, kannst du die offizielle gehostete Version nutzen:

**[Hier geht es zur offiziellen Online-Version von „Ad Astra“](https://escapp.es/escapeRooms/1053/join)**

---

## 2. Lokale Escapp-Version & Installation
Falls du die Escapp-Plattform lokal auf deinem Rechner betreiben möchtest, findest du hier alle notwendigen Installationshinweise.

### Voraussetzungen
* **Node.js** (empfohlen: v18.x oder neuer) & npm
* Git

### Installationsschritte
1. **Offizielles Repository von Escapp klonen:**
   Link: https://github.com/IGLUE-project/escapp
   ```bash
   git clone https://github.com/IGLUE-project/escapp.git
   cd NAME DES REPO
3. **Abhängigkeiten installieren:**
   ```bash
   npm install
4. Einrichtung TODO
5. **Anwendung starten:**
   ```bash
   npm run start  OR  npm run dev

Über die Import Funktion wähle dann escape-room-1053.

---

## 3. Player-Variante der Debugging-Rätsel
Für die praktischen Aufgaben des Escape Rooms benötigt man das hier bereitgestellte Java-Projekt, das die fehlerhaften Code-Komponenten sowie Testklassen enthält.

Download: 
1. Das Repository clonen und den Ordner Rätsel öffnen.
2. Anschließend diesen in IDE wie IntelliJ als Projekt öffnen.
3. Prüfen, ob Klassen kompiliert werden können. Falls nicht, notwendige Abhängigkeiten installieren (z.B. Maven).
