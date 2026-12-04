
package collage;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class CollageApplication extends Application {

    @Override
    public void start(Stage stage) {

        // Load the original image
        Image sourceImage = new Image("file:monalisa.png");

        PixelReader imageReader = sourceImage.getPixelReader();

        int width = (int) sourceImage.getWidth();
        int height = (int) sourceImage.getHeight();

        // Create the target image with the original dimensions
        WritableImage targetImage = new WritableImage(width, height);

        PixelWriter imageWriter = targetImage.getPixelWriter();

        // Create four smaller images and apply the negative effect
        for (int y = 0; y < height / 2; y++) {
            for (int x = 0; x < width / 2; x++) {

                // Read every second pixel from the original image
                Color originalColor = imageReader.getColor(x * 2, y * 2);

                // Calculate the negative color
                double red = 1.0 - originalColor.getRed();
                double green = 1.0 - originalColor.getGreen();
                double blue = 1.0 - originalColor.getBlue();
                double opacity = originalColor.getOpacity();

                Color negativeColor =
                        new Color(red, green, blue, opacity);

                // Top-left image
                imageWriter.setColor(x, y, negativeColor);

                // Top-right image
                imageWriter.setColor(x + width / 2, y, negativeColor);

                // Bottom-left image
                imageWriter.setColor(x, y + height / 2, negativeColor);

                // Bottom-right image
                imageWriter.setColor(
                        x + width / 2,
                        y + height / 2,
                        negativeColor
                );
            }
        }

        // Display the finished collage
        ImageView imageView = new ImageView(targetImage);

        Pane pane = new Pane();
        pane.getChildren().add(imageView);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
