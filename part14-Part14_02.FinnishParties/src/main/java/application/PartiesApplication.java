
package application;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;

public class PartiesApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Create the X and Y axes
        NumberAxis xAxis = new NumberAxis(1968, 2008, 4);
        NumberAxis yAxis = new NumberAxis();

        // Set labels for the axes
        xAxis.setLabel("Year");
        yAxis.setLabel("Relative support (%)");

        // Create the line chart
        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Relative support of Finnish parties");

        // Read the data from the file
        Path file = Paths.get("partiesdata.tsv");

        if (!Files.exists(file)) {
            file = Paths.get("src/main/resources/partiesdata.tsv");
        }

        List<String> lines = Files.readAllLines(file);

        // Read the years from the first row
        String[] years = lines.get(0).split("\t");

        // Process each party
        for (int i = 1; i < lines.size(); i++) {

            String[] pieces = lines.get(i).split("\t", -1);

            // Create a separate data series for each party
            XYChart.Series<Number, Number> data = new XYChart.Series<>();

            String party = pieces[0];
            data.setName(party);

            // Add the party's support numbers to its series
            for (int j = 1; j < pieces.length; j++) {

                if (pieces[j].isEmpty() || pieces[j].equals("-")) {
                    continue;
                }

                int year = Integer.parseInt(years[j]);
                double support = Double.valueOf(pieces[j]);

                data.getData().add(new XYChart.Data<>(year, support));
            }

            // Add the party's series to the chart
            lineChart.getData().add(data);
        }

        // Display the chart
        Scene scene = new Scene(lineChart, 800, 600);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
