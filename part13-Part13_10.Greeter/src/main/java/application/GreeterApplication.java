
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GreeterApplication extends Application {

    @Override
    public void start(Stage window) {

        // FIRST VIEW: Ask for the user's name

        Label instruction = new Label("Enter your name:");
        TextField nameField = new TextField();
        Button startButton = new Button("Continue");

        VBox firstLayout = new VBox();

        firstLayout.getChildren().addAll(instruction, nameField, startButton);

        Scene firstView = new Scene(firstLayout);


        // SECOND VIEW: Display the greeting

        Label welcomeText = new Label();

        VBox secondLayout = new VBox();
        secondLayout.getChildren().add(welcomeText);

        Scene secondView = new Scene(secondLayout);


        // BUTTON EVENT

        startButton.setOnAction(event -> {
            String name = nameField.getText();

            welcomeText.setText("Welcome " + name + "!");

            window.setScene(secondView);
        });


        // DISPLAY FIRST VIEW

        window.setScene(firstView);
        window.show();
    }

    public static void main(String[] args) {
        launch(GreeterApplication.class);
    }
}
