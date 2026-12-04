
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SavingsCalculatorApplication extends Application {

    @Override
    public void start(Stage stage) {

        // Create the axes
        NumberAxis xAxis = new NumberAxis(0, 30, 1);
        NumberAxis yAxis = new NumberAxis();

        xAxis.setLabel("Years");
        yAxis.setLabel("Savings");

        // Create the line chart
        LineChart<Number, Number> lineChart =
                new LineChart<>(xAxis, yAxis);

        lineChart.setTitle("Savings calculator");

        // Create the sliders
        Slider monthlySlider = new Slider(25, 250, 25);
        Slider interestSlider = new Slider(0, 10, 0);

        // Configure the sliders
        monthlySlider.setShowTickLabels(true);
        monthlySlider.setShowTickMarks(true);
        monthlySlider.setMajorTickUnit(25);
        monthlySlider.setBlockIncrement(1);

        interestSlider.setShowTickLabels(true);
        interestSlider.setShowTickMarks(true);
        interestSlider.setMajorTickUnit(1);
        interestSlider.setBlockIncrement(0.1);

        // Create labels
        Label monthlyText = new Label("Monthly savings");
        Label monthlyValue = new Label("25 €");

        Label interestText = new Label("Yearly interest rate");
        Label interestValue = new Label("0.0 %");

        // Create the first BorderPane
        BorderPane monthlyPane = new BorderPane();
        monthlyPane.setLeft(monthlyText);
        monthlyPane.setCenter(monthlySlider);
        monthlyPane.setRight(monthlyValue);

        // Create the second BorderPane
        BorderPane interestPane = new BorderPane();
        interestPane.setLeft(interestText);
        interestPane.setCenter(interestSlider);
        interestPane.setRight(interestValue);

        // Place both BorderPanes inside a VBox
        VBox topPane = new VBox(10);
        topPane.getChildren().addAll(monthlyPane, interestPane);

        // Create the main BorderPane
        BorderPane mainPane = new BorderPane();
        mainPane.setTop(topPane);
        mainPane.setCenter(lineChart);

        // Update the chart whenever a slider changes
        monthlySlider.valueProperty().addListener((obs, oldValue, newValue) -> {
            monthlyValue.setText(String.format("%.0f €", newValue.doubleValue()));
            updateChart(lineChart, monthlySlider.getValue(), interestSlider.getValue());
        });

        interestSlider.valueProperty().addListener((obs, oldValue, newValue) -> {
            interestValue.setText(String.format("%.1f %%", newValue.doubleValue()));
            updateChart(lineChart, monthlySlider.getValue(), interestSlider.getValue());
        });

        // Display the initial chart
        updateChart(lineChart, monthlySlider.getValue(), interestSlider.getValue());

        // Create and display the scene
        Scene scene = new Scene(mainPane, 800, 600);
        stage.setScene(scene);
        stage.show();
    }

    private void updateChart(LineChart<Number, Number> chart,
                             double monthlySavings,
                             double interestRate) {

        // Create the two data series
        XYChart.Series<Number, Number> savingsData = new XYChart.Series<>();
        savingsData.setName("Savings");

        XYChart.Series<Number, Number> interestData = new XYChart.Series<>();
        interestData.setName("Savings with interest");

        double savings = 0;
        double savingsWithInterest = 0;

        // Calculate savings for 30 years
        for (int year = 0; year <= 30; year++) {

            savingsData.getData().add(
                    new XYChart.Data<>(year, savings)
            );

            interestData.getData().add(
                    new XYChart.Data<>(year, savingsWithInterest)
            );

            savings += monthlySavings * 12;

            savingsWithInterest =
                    (savingsWithInterest + monthlySavings * 12)
                    * (1 + interestRate / 100);
        }

        // Replace the chart data
        chart.getData().clear();
        chart.getData().addAll(savingsData, interestData);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
