# CarParking

Simple Java parking lot example. Main entry point is `src\Main.java`. The application uses `Tickets\ticket.txt` for simple persistence.

Project description
- Minimal demo of parking management: vehicles, park places and tickets. Intended for learning and quick runs.

Project structure
- `src\Main.java` \- application entry
- `src\Test\Test.java` \- test / demo runner
- `src\Park\CarPark.java` \- parking management
- `src\Park\ParkPlace.java` \- individual parking place
- `src\Ticket\Ticket.java` \- ticket model and parser
- `src\Vehicle\Vehicle.java` \- vehicle model
- `Tickets\ticket.txt` \- sample / persistence file

Build & run
- Open the project folder `CarParking`
- Run `src\Main.java`

Example ticket format
```
Ticket Info
 Plate Number: EZ123AB
 Size: 4
 Entry: Sun Oct 26 17:02:20 CET 2025
 Exit: Sun Oct 26 18:02:20 CET 2025
 Hour: 1
 Fee: 20.0

Size Info: 1 = Motorcycle, 2 = Car, 3 = Truck
```