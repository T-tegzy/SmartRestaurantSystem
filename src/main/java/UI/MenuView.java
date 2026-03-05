package UI;

import java.util.List;
import java.util.stream.Collectors;

import creational.singleton.MenuManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Drink;
import model.MenuItem;
        
public class MenuView {
    
        private final Stage stage;
    
        public MenuView(Stage stage) {
            this.stage = stage;
        }
    
        public Scene getScene() {
    
            Label title = new Label("Restaurant Menu");
            title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
    
            // Get menu items and separate by type
            List<MenuItem> allItems = MenuManager.getInstance().getMenuItems();
            List<MenuItem> meals = allItems.stream()
                .filter(item -> !(item instanceof Drink))
                .collect(Collectors.toList());
            List<MenuItem> drinks = allItems.stream()
                .filter(item -> item instanceof Drink)
                .collect(Collectors.toList());

            // Meals Section
            Label mealsLabel = new Label("Meals:");
            mealsLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

            ListView<MenuItem> mealsListView = new ListView<>();
            mealsListView.getSelectionModel().setSelectionMode(javafx.scene.control.SelectionMode.MULTIPLE);
            mealsListView.getItems().addAll(meals);
            mealsListView.setPrefHeight(150);

            // Drinks Section
            Label drinksLabel = new Label("Drinks:");
            drinksLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

            ListView<MenuItem> drinksListView = new ListView<>();
            drinksListView.getSelectionModel().setSelectionMode(javafx.scene.control.SelectionMode.MULTIPLE);
            drinksListView.getItems().addAll(drinks);
            drinksListView.setPrefHeight(150);
    
            Button backButton = new Button("Back to Dashboard");
            Button orderButton = new Button("Place Order");
    
            backButton.setPrefWidth(200);
            orderButton.setPrefWidth(200);
    
            VBox layout = new VBox(15);
            layout.setAlignment(Pos.CENTER);
            layout.getChildren().addAll(title, mealsLabel, mealsListView, drinksLabel, drinksListView, orderButton, backButton);
    
            Scene scene = new Scene(layout, 600, 600);
    
            // Navigation
            backButton.setOnAction(e -> {
                DashboardView dashboard = new DashboardView(stage);
                stage.setScene(dashboard.getScene());
            });
    
            orderButton.setOnAction(e -> {
                List<MenuItem> selectedItems = new java.util.ArrayList<>();
                selectedItems.addAll(mealsListView.getSelectionModel().getSelectedItems());
                selectedItems.addAll(drinksListView.getSelectionModel().getSelectedItems());
                
                if (selectedItems.isEmpty()) {
                    // Show error - no items selected
                    return;
                }
                OrderView orderView = new OrderView(stage, selectedItems);
                stage.setScene(orderView.getScene());
            });
    
            return scene;
        }
    }
