
package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class PracticeView {

    private Dictionary dictionary;
    private String word;

    public PracticeView(Dictionary dictionary) {
        this.dictionary = dictionary;
    }

    public Parent getView() {

        GridPane layout = new GridPane();

        this.word = dictionary.getRandomWord();

        Label wordInstruction;
        TextField translationField = new TextField();
        Button checkButton = new Button("Check");
        Label feedback = new Label("");

        layout.setAlignment(Pos.CENTER);
        layout.setVgap(10);
        layout.setHgap(10);
        layout.setPadding(new Insets(10, 10, 10, 10));

        if (this.word == null) {
            wordInstruction = new Label("No words available. Enter new words first.");
            translationField.setDisable(true);
            checkButton.setDisable(true);
        } else {
            wordInstruction = new Label("Translate the word '" + this.word + "'");
        }

        layout.add(wordInstruction, 0, 0);
        layout.add(translationField, 0, 1);
        layout.add(checkButton, 0, 2);
        layout.add(feedback, 0, 3);

        checkButton.setOnAction(event -> {

            String translation = translationField.getText().trim();

            if (dictionary.get(this.word).equals(translation)) {

                feedback.setText("Correct!");

                this.word = dictionary.getRandomWord();

                wordInstruction.setText(
                    "Translate the word '" + this.word + "'"
                );

                translationField.clear();

            } else {

                feedback.setText(
                    "Incorrect! The correct translation is '" +
                    dictionary.get(this.word) + "'."
                );
            }
        });

        return layout;
    }
}
