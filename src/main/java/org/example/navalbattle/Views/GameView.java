package org.example.navalbattle.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import org.example.navalbattle.Controllers.GameController;
import org.example.navalbattle.Models.*;

import java.io.IOException;
import java.util.function.BiConsumer;




/**
 * Clase GameView.
 */
public class GameView {
    private GridPane mainGrid;
    private GridPane positionGrid;
    private Label remainingBotLabel;
    private Label remainingPlayerLabel;
    private Label turnLabel;
    private TextArea actionsField;
    private GameController gameController;

    private static final String SHIP_COLOR = "#334155";
    private static final String SHIP_BORDER_COLOR = "#000000";
    private static final int SHIP_CORNER_RADIUS = 10;




    /**
     * Load.
     * @return resultado de la operación
     * @throws IOException si ocurre un error durante la operación
     */
    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/org/example/navalbattle/GameView.fxml"
                )
        );
        Parent root = loader.load();

        mainGrid = (GridPane) loader.getNamespace().get("mainGrid");
        positionGrid = (GridPane) loader.getNamespace().get("positionGrid");

        remainingBotLabel = (Label) loader.getNamespace().get("remainingBotLabel");
        remainingPlayerLabel = (Label) loader.getNamespace().get("remainingPlayerLabel");
        turnLabel = (Label) loader.getNamespace().get("turnLabel");

        actionsField = (TextArea) loader.getNamespace().get("actionsField");

        gameController = loader.getController();
        gameController.setView(this);

        BoardView.createBoard(mainGrid);
        BoardView.createBoard(positionGrid);

        return root;
    }



    /**
     * Establece player.
     * @param player parámetro player
     */
    public void setPlayer(Player player) {
        drawPlayerFleet(player);
        updateRemainingShips(0, player.getPositionBoard().getShips().size());
    }

    /**
     * Establece game.
     * @param game parámetro game
     */
    public void setGame(Game game) {
        gameController.setGame(game);
    }





    // ========== visualization ==========
    /**
     * Draw player fleet.
     * @param player parámetro player
     */
    public void drawPlayerFleet(Player player) {
        Board board = player.getPositionBoard();

        for (Ship ship : board.getShips()) {
            if (!ship.isPlaced()) {
                continue;
            }
            int componentIndex = 0;

            for (ShipComponent component : ship.getComponents()) {
                StackPane cell = getCellPane(
                        component.getRow(),
                        component.getColumn(),
                        positionGrid
                );

                if (cell != null) {
                    cell.setStyle(
                            /**
                             * Obtiene ship cell style.
                             * @param ship parámetro ship
                             * @param componentIndex parámetro componentIndex
                             */
                            getShipCellStyle(ship, componentIndex)
                    );
                }
                componentIndex++;
            }
        }
    }



    /**
     * Obtiene ship cell style.
     * @param ship parámetro ship
     * @param componentIndex parámetro componentIndex
     * @return cadena resultante
     */
    private String getShipCellStyle(Ship ship, int componentIndex) {
        int shipSize = ship.getSize();
        int radius = SHIP_CORNER_RADIUS;
        String cornerRadius;

        if (shipSize == 1) {
            cornerRadius = radius + " " + radius + " "
                    + radius + " " + radius;

        } else if (ship.getOrientation() == Orientation.HORIZONTAL) {
            if (componentIndex == 0) {
                cornerRadius = radius + " 0 0 " + radius;

            } else if (componentIndex == shipSize - 1) {
                cornerRadius = "0 " + radius + " " + radius + " 0";

            } else {
                cornerRadius = "0";
            }


        } else {
            if (componentIndex == 0) {
                cornerRadius = radius + " " + radius + " 0 0";

            } else if (componentIndex == shipSize - 1) {
                cornerRadius = "0 0 " + radius + " " + radius;

            } else {
                cornerRadius = "0";
            }
        }
        return "-fx-background-color: " + SHIP_COLOR + ";" +
                "-fx-background-radius: " + cornerRadius + ";" +
                "-fx-border-color: " + SHIP_BORDER_COLOR + ";" +
                "-fx-border-radius: " + cornerRadius + ";";
    }



    /**
     * Show shot result.
     * @param row parámetro row
     * @param column parámetro column
     * @param result parámetro result
     * @param mainBoard parámetro mainBoard
     */
    public void showShotResult(int row, int column,
                               ShotResult result, boolean mainBoard) {
        GridPane grid = mainBoard ? mainGrid : positionGrid;
        StackPane cell = getCellPane(row, column, grid);
        if (cell != null) {
            BoardView.showShotResult(cell, result, mainBoard);
        }
    }



    /**
     * Update sunk ship.
     * @param target parámetro target
     * @param mainBoard parámetro mainBoard
     */
    public void updateSunkShip(Player target, boolean mainBoard) {
        GridPane grid = mainBoard ? mainGrid : positionGrid;

        for (Ship ship : target.getPositionBoard().getShips()) {

            if (!ship.isSunk()) {
                continue;
            }

            for (ShipComponent component : ship.getComponents()) {
                StackPane cell = getCellPane(
                        component.getRow(),
                        component.getColumn(),
                        grid
                );

                if (cell != null) {
                    BoardView.showShotResult(
                            cell,
                            ShotResult.SUNK,
                            mainBoard
                    );
                }
            }
        }
    }



    // ========== Restore boards ==========
    /**
     * Restore boards.
     * @param playerBoard parámetro playerBoard
     * @param machineBoard parámetro machineBoard
     * @param player parámetro player
     * @param machine parámetro machine
     */
    public void restoreBoards(Board playerBoard, Board machineBoard,
                              Player player, Player machine) {
        restoreBoard(playerBoard, positionGrid, false);
        restoreBoard(machineBoard, mainGrid, true);

        updateSunkShip(player, false);
        updateSunkShip(machine, true);
    }



    /**
     * Restore board.
     * @param board parámetro board
     * @param grid parámetro grid
     * @param mainBoard parámetro mainBoard
     */
    private void restoreBoard(Board board, GridPane grid,
                              boolean mainBoard) {
        for (int row = 0; row < board.getSize(); row++) {

            for (int column = 0; column < board.getSize(); column++) {

                CellState state = board.getCell(row, column).getState();

                StackPane cell = getCellPane(row, column, grid);

                if (cell == null) {
                    continue;
                }

                if (state == CellState.WATER) {

                    BoardView.showShotResult(
                            cell, ShotResult.WATER, mainBoard
                    );

                } else if (state == CellState.HIT) {

                    BoardView.showShotResult(
                            cell, ShotResult.HIT, mainBoard
                    );

                } else if (state == CellState.SUNK) {

                    BoardView.showShotResult(
                            cell, ShotResult.SUNK, mainBoard
                    );
                }
            }
        }
    }




    // ========== Board ==========
    /**
     * Configure main board clicks.
     * @param shotHandler parámetro shotHandler
     */
    public void configureMainBoardClicks(
            BiConsumer<Integer, Integer> shotHandler) {

        for (Node node : mainGrid.getChildren()) {

            if (!(node instanceof StackPane)) {
                continue;
            }

            StackPane cell = (StackPane) node;

            Integer row = GridPane.getRowIndex(cell);
            Integer column = GridPane.getColumnIndex(cell);

            int cellRow = row == null ? 0 : row;
            int cellColumn = column == null ? 0 : column;

            cell.setOnMouseClicked(event ->
                    shotHandler.accept(cellRow, cellColumn)
            );
        }
    }



    /**
     * Update board interaction.
     * @param playerTurn parámetro playerTurn
     */
    public void updateBoardInteraction(boolean playerTurn) {

        for (Node node : mainGrid.getChildren()) {
            node.setMouseTransparent(!playerTurn);
        }
    }





    // ========== information ==========
    /**
     * Update remaining ships.
     * @param machineShips parámetro machineShips
     * @param playerShips parámetro playerShips
     */
    public void updateRemainingShips(int machineShips, int playerShips) {
        remainingBotLabel.setText(String.valueOf(machineShips));
        remainingPlayerLabel.setText(String.valueOf(playerShips));
    }


    /**
     * Update turn label.
     * @param nickname parámetro nickname
     */
    public void updateTurnLabel(String nickname) {
        turnLabel.setText(nickname);
    }


    /**
     * Show message.
     * @param message parámetro message
     */
    public void showMessage(String message) {
        actionsField.setText(message);
    }


    /**
     * Obtiene turn label.
     * @return resultado de la operación
     */
    public Label getTurnLabel() {
        return turnLabel;
    }




    // ========== Board utilities ==========
    /**
     * Obtiene cell pane.
     * @param row parámetro row
     * @param column parámetro column
     * @param grid parámetro grid
     * @return resultado de la operación
     */
    private StackPane getCellPane(int row, int column, GridPane grid) {
        for (Node node : grid.getChildren()) {
            Integer nodeRow = GridPane.getRowIndex(node);
            Integer nodeColumn = GridPane.getColumnIndex(node);

            int currentRow = nodeRow == null ? 0 : nodeRow;
            int currentColumn = nodeColumn == null ? 0 : nodeColumn;

            if (currentRow == row && currentColumn == column
                    && node instanceof StackPane) {
                return (StackPane) node;
            }
        }

        return null;
    }
}