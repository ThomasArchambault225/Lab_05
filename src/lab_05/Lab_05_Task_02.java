/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_05;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Lab_05_Task_02 extends Application {

    private ComboBox<String> beverageBox, appetizerBox, mainCourseBox, dessertBox;

    private Label subtotalLabel, taxLabel, tipLabel, totalLabel;

    private double subtotal = 0.0;

    private final double TAX_RATE = 0.13; // 13% tax (you can change this)

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        beverageBox = new ComboBox<>();
        beverageBox.getItems().addAll(
                "Coffee - 2.50", "Tea - 2.00", "Soft Drink - 1.75",
                "Water - 2.95", "Milk - 1.50", "Juice - 2.50"
        );
        beverageBox.setPromptText("Select Beverage");

        appetizerBox = new ComboBox<>();
        appetizerBox.getItems().addAll(
                "Soup - 4.50", "Salad - 3.75", "Spring Rolls - 5.25",
                "Garlic Bread - 3.00", "Chips and Salsa - 6.95"
        );
        appetizerBox.setPromptText("Select Appetizer");

        mainCourseBox = new ComboBox<>();
        mainCourseBox.getItems().addAll(
                "Steak - 15.00", "Grilled Chicken - 13.50", "Chicken Alfredo - 13.95",
                "Turkey Club - 11.90", "Shrimp Scampi - 18.99",
                "Pasta - 11.75", "Fish and Chips - 12.25"
        );
        mainCourseBox.setPromptText("Select Main Course");

        dessertBox = new ComboBox<>();
        dessertBox.getItems().addAll(
                "Apple Pie - 5.95", "Carrot Cake - 4.50",
                "Mud Pie - 4.75", "Pudding - 3.25", "Apple Crisp - 5.98"
        );
        dessertBox.setPromptText("Select Dessert");

        Slider tipSlider = new Slider(0, 20, 0);
        tipSlider.setShowTickMarks(true);
        tipSlider.setShowTickLabels(true);
        tipSlider.setMajorTickUnit(5);

        Label tipPercentLabel = new Label("Tip: 0%");
        tipSlider.valueProperty().addListener((obs, oldVal, newVal)
                -> tipPercentLabel.setText(String.format("Tip: %.0f%%", newVal.doubleValue()))
        );

        subtotalLabel = new Label("Subtotal: $0.00");
        taxLabel = new Label("Tax: $0.00");
        tipLabel = new Label("Tip: $0.00");
        totalLabel = new Label("Total: $0.00");

        Button addButton = new Button("Add Item");
        Button clearButton = new Button("Clear Bill");

        addButton.setOnAction(e -> addSelectedItem(tipSlider.getValue()));
        clearButton.setOnAction(e -> clearBill());

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setVgap(10);
        grid.setHgap(10);

        grid.add(new Label("Beverage:"), 0, 0);
        grid.add(beverageBox, 1, 0);
        grid.add(new Label("Appetizer:"), 0, 1);
        grid.add(appetizerBox, 1, 1);
        grid.add(new Label("Main Course:"), 0, 2);
        grid.add(mainCourseBox, 1, 2);
        grid.add(new Label("Dessert:"), 0, 3);
        grid.add(dessertBox, 1, 3);

        grid.add(tipPercentLabel, 0, 4);
        grid.add(tipSlider, 1, 4);

        HBox buttonBox = new HBox(10, addButton, clearButton);
        buttonBox.setAlignment(Pos.CENTER);
        grid.add(buttonBox, 0, 5, 2, 1);

        grid.add(subtotalLabel, 0, 6);
        grid.add(taxLabel, 0, 7);
        grid.add(tipLabel, 0, 8);
        grid.add(totalLabel, 0, 9);

        Scene scene = new Scene(grid, 400, 400);
        stage.setTitle("Restaurant Bill Calculator");
        stage.setScene(scene);
        stage.show();
    }

    private void addSelectedItem(double tipPercent) {
        String item = null;

        if (beverageBox.getValue() != null) {
            item = beverageBox.getValue();
        } else if (appetizerBox.getValue() != null) {
            item = appetizerBox.getValue();
        } else if (mainCourseBox.getValue() != null) {
            item = mainCourseBox.getValue();
        } else if (dessertBox.getValue() != null) {
            item = dessertBox.getValue();
        }

        if (item != null) {
            double price = Double.parseDouble(item.split("-")[1].trim());
            subtotal += price;

            double tax = subtotal * TAX_RATE;
            double tip = subtotal * (tipPercent / 100.0);
            double total = subtotal + tax + tip;

            subtotalLabel.setText(String.format("Subtotal: $%.2f", subtotal));
            taxLabel.setText(String.format("Tax: $%.2f", tax));
            tipLabel.setText(String.format("Tip: $%.2f", tip));
            totalLabel.setText(String.format("Total: $%.2f", total));

            beverageBox.setValue(null);
            appetizerBox.setValue(null);
            mainCourseBox.setValue(null);
            dessertBox.setValue(null);
        }
    }

    private void clearBill() {
        subtotal = 0.0;
        subtotalLabel.setText("Subtotal: $0.00");
        taxLabel.setText("Tax: $0.00");
        tipLabel.setText("Tip: $0.00");
        totalLabel.setText("Total: $0.00");

        beverageBox.setValue(null);
        appetizerBox.setValue(null);
        mainCourseBox.setValue(null);
        dessertBox.setValue(null);
    }
}
