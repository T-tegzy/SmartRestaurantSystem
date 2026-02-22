package UI;

import java.util.List;

import creational.singleton.MenuManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.MenuItem;
        
public class MenuView {
    
        private final Stage stage;
    
        public MenuView(Stage stage) {
            this.stage = stage;
        }
    
        public Scene getScene() {
    
            Label title = new Label("Restaurant Menu");
            title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
    
            ListView<MenuItem> menuList = new ListView<>();
            menuList.getSelectionModel().setSelectionMode(javafx.scene.control.SelectionMode.MULTIPLE);
    
            // Get menu items from your existing Singleton
            List<MenuItem> meals = MenuManager.getInstance().getMenuItems();
            menuList.getItems().addAll(meals);
    
            Button backButton = new Button("Back to Dashboard");
            Button orderButton = new Button("Place Order");
    
            backButton.setPrefWidth(200);
            orderButton.setPrefWidth(200);
    
            VBox layout = new VBox(15);
            layout.setAlignment(Pos.CENTER);
            layout.getChildren().addAll(title, menuList, orderButton, backButton);
    
            Scene scene = new Scene(layout, 600, 450);
    
            // Navigation
            backButton.setOnAction(e -> {
                DashboardView dashboard = new DashboardView(stage);
                stage.setScene(dashboard.getScene());
            });
    
            orderButton.setOnAction(e -> {
                List<MenuItem> selectedItems = menuList.getSelectionModel().getSelectedItems();
                if (selectedItems.isEmpty()) {
                    // Show error - no items selected
                    return;
                }
                OrderView orderView = new OrderView(stage, new java.util.ArrayList<>(selectedItems));
                stage.setScene(orderView.getScene());
            });
    
            return scene;
        }
    }
