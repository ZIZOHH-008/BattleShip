# AGENTS.md

## Project
- Java 21 + JavaFX 21 Maven app (`pom.xml`); module name `org.example.navalbattle`.
- Run app: `./mvnw clean javafx:run` (configured main class: `org.example.navalbattle/org.example.navalbattle.NavalBattleApp`).
- Tests: `./mvnw test` / single test `./mvnw -Dtest=ClassNameTest test` (JUnit Jupiter deps are present; there are currently no `src/test` classes).

## Code map / wiring
- Entry points: `src/main/java/org/example/navalbattle/Launcher.java` and `NavalBattleApp.java` (starts with `WelcomeView`).
- Packages are split as `Controllers`, `Models`, `Views`, `Saved`, `Threads`, `Utils` under `org.example.navalbattle`; FXML lives in `src/main/resources/org/example/navalbattle/*.fxml` and is loaded by the matching `Views/*View` class.
- FXML controllers are declared via `fx:controller`; views commonly load with `FXMLLoader`, then grab the controller/named nodes from the loader and call setup methods (`setPlayer(...)`, `BoardView.createBoard(...)`). Keep FXML `fx:id`/controller names in sync with code.
- `module-info.java` only opens `org.example.navalbattle`, `.Controllers`, `.Views` to `javafx.fxml` and exports `org.example.navalbattle`; adding FXML-loaded/reflection-used packages may require updating it.

## Game/domain notes (verify before changing)
- Core model is in `Models`: `Player` owns a 10x10 `Board`; `Board` holds `Cell[][]` and placed `Ship`s. `Ship.place(...)` builds `ShipComponent`s; `Board.canPlaceShip/placeShip` expect a placed ship and validate bounds/overlap.
- Fleet composition/placement flow is currently implemented in `Controllers/PositionController#createFleet` and drag/drop placement UI; `GameController` currently renders the player's placed fleet on the position grid.
- `Game`, `Machine`, `ShipFactory`, `IShootStrategy`, `Saved/*`, and `Utils/*` are partially stubbed; `README.md`/`AboutGame.md` describe intended gameplay and remaining work.
- Project constraints from README: persistence must include serializable board/game state plus flat files for nickname/sunk-ship count; required patterns include Factory Method (`ShipFactory`), Facade (`Game`), Strategy (shooting AI) and others listed there. Prefer aligning new work with those constraints over inventing new structure.
