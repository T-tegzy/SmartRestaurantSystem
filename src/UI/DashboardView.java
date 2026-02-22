package UI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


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
        ordersButton.setOnAction(e -> System.out.println("Go to Orders"));
        exitButton.setOnAction(e -> stage.close());

        return scene;
    }
}

