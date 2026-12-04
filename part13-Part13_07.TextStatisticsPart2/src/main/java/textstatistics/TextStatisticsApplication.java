
package textstatistics;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.Arrays;

public class TextStatisticsApplication extends Application {

    @Override
    public void start(Stage window) {

        TextArea textArea = new TextArea();

        Label letters = new Label("Letters: 0");
        Label words = new Label("Words: 0");
        Label longest = new Label("The longest word is: ");

        HBox statistics = new HBox();
        statistics.setSpacing(20);
        statistics.setPadding(new Insets(10));

        statistics.getChildren().addAll(letters, words, longest);

        BorderPane layout = new BorderPane();
        layout.setCenter(textArea);
        layout.setBottom(statistics);

        textArea.textProperty().addListener((change, oldValue, newValue) -> {

            String text = newValue.trim();

            if (text.isEmpty()) {
                letters.setText("Letters: 0");
                words.setText("Words: 0");
                longest.setText("The longest word is: ");
                return;
            }

            String[] parts = text.split("\\s+");

            int characterCount = newValue.length();
            int wordCount = parts.length;

            String longestWord = Arrays.stream(parts)
                    .max((s1, s2) -> s1.length() - s2.length())
                    .get();

            letters.setText("Letters: " + characterCount);
            words.setText("Words: " + wordCount);
            longest.setText("The longest word is: " + longestWord);
        });

        Scene scene = new Scene(layout, 400, 300);

        window.setScene(scene);
        window.setTitle("Text statistics");
        window.show();
    }

    public static void main(String[] args) {
        launch(TextStatisticsApplication.class);
    }
}
