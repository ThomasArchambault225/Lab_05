/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab_05;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 *
 * @author 6323574
 */
public class Lab_05 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        ListView<String> bagList = new ListView<>();
        bagList.getItems().addAll(
                "Full Decorative",
                "Beaded",
                "Pirate Design",
                "Fringed",
                "Leather",
                "Plain"
        );
        bagList.setPrefHeight(120);
        ComboBox<Integer> quantityBox = new ComboBox<>();
        for (int i = 1; i <= 10; i++) {
            quantityBox.getItems().add(i);
        }
        quantityBox.setValue(1);

        RadioButton small = new RadioButton("Small");
        RadioButton medium = new RadioButton("Medium");
        RadioButton large = new RadioButton("Large");

        ToggleGroup sizeGroup = new ToggleGroup();
        small.setToggleGroup(sizeGroup);
        medium.setToggleGroup(sizeGroup);
        large.setToggleGroup(sizeGroup);

        Button orderBtn = new Button("Place Order");
        Button clearBtn = new Button("Clear Selections");

        Label messageLabel = new Label();

        VBox leftBox = new VBox(10, new Label("Select Bag Style:"), bagList);
        VBox rightBox = new VBox(10, new Label("Select Quantity:"), quantityBox,
                new Label("Select Size:"), small, medium, large);
        HBox buttonBox = new HBox(10, orderBtn, clearBtn);
        VBox mainBox = new VBox(15, new HBox(20, leftBox, rightBox), buttonBox, messageLabel);
        mainBox.setPadding(new Insets(20));

        orderBtn.setOnAction(e -> {
            String bag = bagList.getSelectionModel().getSelectedItem();
            Integer quantity = quantityBox.getValue();
            RadioButton selectedSize = (RadioButton) sizeGroup.getSelectedToggle();

            if (bag == null || selectedSize == null) {
                messageLabel.setText("⚠ Please select a bag and size.");
            } else {
                String size = selectedSize.getText();
                messageLabel.setText("You ordered " + quantity + " " + size + " " + bag + " bag(s).");
            }
        });

        clearBtn.setOnAction(e -> {
            bagList.getSelectionModel().clearSelection();
            sizeGroup.getSelectedToggle().setSelected(false);
            quantityBox.setValue(1);
            messageLabel.setText("");
        });

        Scene scene = new Scene(mainBox, 500, 300);
        stage.setTitle("Bag Order Form");
        stage.setScene(scene);
        stage.show();
    }

}
