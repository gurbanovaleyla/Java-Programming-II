
package smiley;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.stage.Stage;

public class SmileyApplication extends Application {

    @Override
    public void start(Stage window) {

        // Create the canvas
        Canvas canvas = new Canvas(400, 400);

        // Get the GraphicsContext
        GraphicsContext painter = canvas.getGraphicsContext2D();

        // Draw the white background
        painter.setFill(Color.WHITE);
        painter.fillRect(0, 0, 400, 400);

        // Draw the black face
        painter.setFill(Color.BLACK);
        painter.fillOval(100, 100, 200, 200);

        // Draw the white eyes
        painter.setFill(Color.WHITE);
        painter.fillOval(145, 150, 25, 25);
        painter.fillOval(230, 150, 25, 25);

        // Draw the smile
        painter.setStroke(Color.WHITE);
        painter.setLineWidth(6);
        painter.strokeArc(140, 180, 120, 80, 180, 180, ArcType.OPEN);

        // Create the layout
        BorderPane layout = new BorderPane();
        layout.setCenter(canvas);

        // Create the scene and display the window
        Scene scene = new Scene(layout);
        window.setScene(scene);
        window.show();
    }

    public static void main(String[] args) {
        launch(SmileyApplication.class);
    }
}

