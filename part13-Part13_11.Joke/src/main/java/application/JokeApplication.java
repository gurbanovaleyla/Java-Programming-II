
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class JokeApplication extends Application {

    @Override
    public void start(Stage window) {

        // 1. Create main layout
        BorderPane layout = new BorderPane();

        // 2. Create menu buttons
        Button joke = new Button("Joke");
        Button answer = new Button("Answer");
        Button explanation = new Button("Explanation");

        // 3. Create menu
        HBox menu = new HBox();
        menu.getChildren().addAll(joke, answer, explanation);

        layout.setTop(menu);

        // 4. Create views
        StackPane jokeView = createView("What do you call a bear with no teeth?");
        StackPane answerView = createView("A gummy bear.");
        StackPane explanationView = createView(
                "Because a gummy bear is a soft candy, " +
                "and a bear without teeth would be gummy!"
        );

        // 5. Connect buttons to views
        joke.setOnAction(event -> layout.setCenter(jokeView));
        answer.setOnAction(event -> layout.setCenter(answerView));
        explanation.setOnAction(event -> layout.setCenter(explanationView));

        // 6. Set initial view
        layout.setCenter(jokeView);

        // 7. Create scene and display window
        Scene scene = new Scene(layout);

        window.setScene(scene);
        window.show();
    }

    private StackPane createView(String text) {

        StackPane layout = new StackPane();
        layout.getChildren().add(new Label(text));

        return layout;
    }

    public static void main(String[] args) {
        launch(JokeApplication.class);
    }
}
