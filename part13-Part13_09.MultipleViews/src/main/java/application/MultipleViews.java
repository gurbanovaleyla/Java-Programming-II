
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class MultipleViews extends Application {

    @Override
    public void start(Stage window) {

        // FIRST VIEW
        BorderPane firstLayout = new BorderPane();

        Label firstText = new Label("First view!");
        Button toSecond = new Button("To the second view!");

        firstLayout.setTop(firstText);
        firstLayout.setCenter(toSecond);

        Scene firstScene = new Scene(firstLayout);


        // SECOND VIEW
        VBox secondLayout = new VBox();

        Button toThird = new Button("To the third view!");
        Label secondText = new Label("Second view!");

        secondLayout.getChildren().addAll(toThird, secondText);

        Scene secondScene = new Scene(secondLayout);


        // THIRD VIEW
        GridPane thirdLayout = new GridPane();

        Label thirdText = new Label("Third view!");
        Button toFirst = new Button("To the first view!");

        thirdLayout.add(thirdText, 0, 0);
        thirdLayout.add(toFirst, 1, 1);

        Scene thirdScene = new Scene(thirdLayout);


        // BUTTON EVENTS
        toSecond.setOnAction(event -> {
            window.setScene(secondScene);
        });

        toThird.setOnAction(event -> {
            window.setScene(thirdScene);
        });

        toFirst.setOnAction(event -> {
            window.setScene(firstScene);
        });


        // START WITH FIRST VIEW
        window.setScene(firstScene);
        window.show();
    }

    public static void main(String[] args) {
        launch(MultipleViews.class);
    }
}
