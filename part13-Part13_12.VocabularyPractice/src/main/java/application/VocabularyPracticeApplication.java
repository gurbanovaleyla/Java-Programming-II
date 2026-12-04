
package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class VocabularyPracticeApplication extends Application {

    private Dictionary dictionary;

    @Override
    public void init() {
        this.dictionary = new Dictionary();
    }

    @Override
    public void start(Stage stage) {

        // Create the views
        PracticeView practiceView = new PracticeView(dictionary);
        InputView inputView = new InputView(dictionary);

        // Create main layout
        BorderPane layout = new BorderPane();

        // Create menu
        HBox menu = new HBox();
        menu.setPadding(new Insets(20, 20, 20, 20));
        menu.setSpacing(10);

        // Create buttons
        Button enterButton = new Button("Enter new words");
        Button practiceButton = new Button("Practice");

        // Add buttons to menu
        menu.getChildren().addAll(enterButton, practiceButton);

        layout.setTop(menu);

        // Connect buttons to views
        enterButton.setOnAction(event ->
            layout.setCenter(inputView.getView())
        );

        practiceButton.setOnAction(event ->
            layout.setCenter(practiceView.getView())
        );

        // Initial view
        layout.setCenter(inputView.getView());

        // Create scene
        Scene scene = new Scene(layout, 400, 300);

        // Display application
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(VocabularyPracticeApplication.class);
    }
}
