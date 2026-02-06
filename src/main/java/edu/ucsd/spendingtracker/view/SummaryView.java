package edu.ucsd.spendingtracker.view;

import edu.ucsd.spendingtracker.view.charts.IChartProvider;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;
import javafx.scene.Node;

public class SummaryView extends VBox {
    private final Label totalLabel = new Label();
    private final Button backButton = new Button("Back to Expenses");

    private final ComboBox<IChartProvider> chartSelector = new ComboBox<>();
    private final StackPane chartContainer = new StackPane();
    

    public SummaryView() {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);
        this.setPadding(new Insets(30));
        this.setStyle("-fx-background-color: #FFFFFF;");

        Label title = new Label("Total Spending");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        totalLabel.setStyle("-fx-font-size: 32px; -fx-text-fill: #2E7D32;");

        chartSelector.setPromptText("Select Visualization Type");
        chartSelector.setPrefWidth(200);
        
        chartSelector.setConverter(new StringConverter<IChartProvider>() {
            @Override
            public String toString(IChartProvider provider) {
                return (provider == null) ? "" : provider.getDisplayName();
            }

            @Override
            public IChartProvider fromString(String string) {
                return null; 
            }
        });
        
        this.getChildren().addAll(title, totalLabel, chartSelector, chartContainer, backButton);
    }

    public void setChartDisplay(Node chartNode) {
        chartContainer.getChildren().clear();
        if (chartNode != null) {
            chartContainer.getChildren().add(chartNode);
        }
    }
    public void setTotal(double total) {
        totalLabel.setText("$" + String.format("%.2f", total));
    }
    
    public Button getBackButton() {
        return backButton;
    }

    public ComboBox<IChartProvider> getChartSelector() { 
        return chartSelector;
    }
}