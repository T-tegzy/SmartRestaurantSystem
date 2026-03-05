package UI;

import dao.OrderDAO;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.List;


public class DashboardView {

    private final  Stage stage;

    public DashboardView(Stage stage) {
        this.stage = stage;
    }

    public Scene getScene() {

        Label title = new Label("Dashboard");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button menuButton = new Button("Menu");
        Button ordersButton = new Button("Cart");
        Button exitButton = new Button("Exit");

        menuButton.setPrefWidth(200);
        ordersButton.setPrefWidth(200);
        exitButton.setPrefWidth(200);

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER  );
        layout.getChildren().addAll(title, menuButton, ordersButton, exitButton);

        Scene scene = new Scene(layout, 600, 400);

        // Navigation
        menuButton.setOnAction(e -> {
            MenuView menu = new MenuView(stage);
            stage.setScene(menu.getScene());
        });
        ordersButton.setOnAction(e -> {
            // Fetch and display orders from database
            OrderDAO orderDAO = new OrderDAO();
            List<String> orders = orderDAO.getAllOrders();

            // Create orders view
            VBox ordersContainer = new VBox(15);
            ordersContainer.setStyle("-fx-padding: 10; -fx-border-color: #e0e0e0; -fx-border-width: 1;");
            ordersContainer.setAlignment(Pos.TOP_CENTER);

            if (orders.isEmpty()) {
                Label noOrdersLabel = new Label("No orders found.");
                noOrdersLabel.setStyle("-fx-font-size: 14px;");
                ordersContainer.getChildren().add(noOrdersLabel);
            } else {
                for (String order : orders) {
                    Label orderLabel = new Label(order);
                    orderLabel.setStyle("-fx-font-size: 12px; -fx-wrap-text: true; -fx-padding: 10;");
                    orderLabel.setWrapText(true);
                    orderLabel.setMinHeight(80);
                    ordersContainer.getChildren().add(orderLabel);
                }
            }

            // Wrap in scroll pane
            ScrollPane scrollPane = new ScrollPane(ordersContainer);
            scrollPane.setFitToWidth(true);
            scrollPane.setPrefHeight(350);

            // Back button
            Button backButton = new Button("Back to Dashboard");
            backButton.setPrefWidth(200);

            VBox ordersLayout = new VBox(15);
            ordersLayout.setAlignment(Pos.TOP_CENTER);
            ordersLayout.setStyle("-fx-padding: 20;");
            ordersLayout.getChildren().addAll(
                new Label("Order History") {{ setStyle("-fx-font-size: 18px; -fx-font-weight: bold;"); }},
                scrollPane,
                backButton
            );

            Scene ordersScene = new Scene(ordersLayout, 700, 600);
            backButton.setOnAction(back -> stage.setScene(getScene()));
            stage.setScene(ordersScene);
        });
        exitButton.setOnAction(e -> stage.close());

        return scene;
    }
}

