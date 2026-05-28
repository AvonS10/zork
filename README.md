# Zork — Dark Souls III Version
 
A small command-line text-adventure in Java, themed around the pilgrimage of
Dark Souls III. Built for HW3 to practice OO design, SOLID, and the Command,
Strategy, and Factory patterns.
 
Play an Unkindled Ashen One through ten levels — from the Undead Asylum to the
Kiln of the First Flame — defeating bosses, collecting the Cinders of the Lords,
and linking the First Flame.
 
## Requirements
 
- Java 21
- Maven
## Build & Run
 
```bash
mvn clean package
java -jar target/ssc-y25t3-zork-AvonS10-1.0-SNAPSHOT.jar
```
 
Or run without packaging:
 
```bash
mvn exec:java
```
 
Run the tests:
 
```bash
mvn test
```
 
## Commands
 
| Command | What it does |
|---|---|
| `info` | Show your stats, room, and current objective |
| `look` | Describe your surroundings |
| `go <direction>` | Move north / east / south / west |
| `take <item>` | Pick up an item |
| `drop <item>` | Drop an item |
| `inventory` | List what you're carrying |
| `attack <monster> with <weapon>` | Fight a monster |
| `help` | List all commands |
| `quit` | Exit the game |
 
Verbs and names are case-insensitive, and most commands have short aliases
(e.g. `l` for look, `i` for inventory). Type `help` in-game to see them.
 
## Gameplay
 
- Defeat monsters to grow stronger (attack power rises with each kill).
- Each level has an objective: defeat a boss, defeat everything, or reach a room.
- Some doors are locked and need the right key.
- Clear all ten levels to win.
 
