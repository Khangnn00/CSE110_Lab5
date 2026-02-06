//accidentally used main
package edu.ucsd.spendingtracker.view.charts;

import java.util.Map;

import edu.ucsd.spendingtracker.model.Category;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.chart.PieChart;

public class PieChartProvider implements IChartProvider {

    @Override
    public Node createChart(Map<Category, Double> data) {

        PieChart chart = new PieChart();
        chart.setLegendVisible(false);
        chart.setLabelsVisible(true);
        
        // Add ALL categories explicitly (force small value for zeros)
        for (Category c : Category.values()) {
            double amount = data.getOrDefault(c, 0.0);
            double value = (amount == 0.0) ? 1.0 : amount; // make zero slices visible
            chart.getData().add(new PieChart.Data(c.name(), value));
        }

        // Apply colors AFTER JavaFX creates nodes
        Platform.runLater(() -> {
            for (PieChart.Data entry : chart.getData()) {
                String color = Category.valueOf(entry.getName()).color;
                if (entry.getNode() != null) {
                    entry.getNode().setStyle("-fx-pie-color: " + color + ";");
                }
            }
        });

        return chart;
    }

    @Override
    public String getDisplayName() {
        return "Pie Chart";
    }
}
