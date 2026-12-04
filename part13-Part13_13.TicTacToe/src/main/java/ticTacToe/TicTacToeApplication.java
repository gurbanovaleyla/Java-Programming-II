
package ticTacToe;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class TicTacToeApplication extends Application {

    @Override
    public void start(Stage window) {

        // Main layout
        BorderPane layout = new BorderPane();

        // Turn information
        Label turnText = new Label("Turn: X");
        layout.setTop(turnText);

        // Game board
        GridPane grid = new GridPane();

        // Store all buttons
        Button[][] buttons = new Button[3][3];

        // Track the current player and game status
        boolean[] xTurn = {true};
        boolean[] gameOver = {false};

        // Create 9 buttons
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                Button button = new Button(" ");
                button.setFont(Font.font("Monospaced", 40));

                button.setPrefSize(100, 100);

                buttons[row][col] = button;

                button.setOnAction(event -> {

                    if (gameOver[0]) {
                        return;
                    }

                    if (!button.getText().equals(" ")) {
                        return;
                    }

                    String player = xTurn[0] ? "X" : "O";

                    button.setText(player);

                    // Check whether the player has won
                    if (hasWon(buttons, player)) {
                        turnText.setText("The end!");
                        gameOver[0] = true;
                        return;
                    }

                    // Switch turns
                    xTurn[0] = !xTurn[0];

                    if (xTurn[0]) {
                        turnText.setText("Turn: X");
                    } else {
                        turnText.setText("Turn: O");
                    }
                });

                grid.add(button, col, row);
            }
        }

        layout.setCenter(grid);

        // Create scene
        Scene scene = new Scene(layout);

        window.setScene(scene);
        window.show();
    }

    // Check winning combinations
    private boolean hasWon(Button[][] buttons, String player) {

        // Check rows and columns
        for (int i = 0; i < 3; i++) {

            if (buttons[i][0].getText().equals(player)
                    && buttons[i][1].getText().equals(player)
                    && buttons[i][2].getText().equals(player)) {
                return true;
            }

            if (buttons[0][i].getText().equals(player)
                    && buttons[1][i].getText().equals(player)
                    && buttons[2][i].getText().equals(player)) {
                return true;
            }
        }

        // Check first diagonal
        if (buttons[0][0].getText().equals(player)
                && buttons[1][1].getText().equals(player)
                && buttons[2][2].getText().equals(player)) {
            return true;
        }

        // Check second diagonal
        if (buttons[0][2].getText().equals(player)
                && buttons[1][1].getText().equals(player)
                && buttons[2][0].getText().equals(player)) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        launch(TicTacToeApplication.class);
    }
}
