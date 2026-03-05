package UI;

import dao.OrderDAO;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Order;

public class PaymentView {

    private final Stage stage;
    private final Order order;

    public PaymentView(Stage stage, Order order) {
        this.stage = stage;
        this.order = order;
    }

    public Scene getScene() {

        Label title = new Label("Payment");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label summary = new Label(order.getOrderSummary());
        summary.setStyle("-fx-font-size: 12px;");

        Label totalLabel = new Label("Total Amount: £" + order.getTotal());
        totalLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label paymentMethodLabel = new Label("Select Payment Method:");
        paymentMethodLabel.setStyle("-fx-font-size: 14px;");

        ToggleGroup paymentGroup = new ToggleGroup();

        RadioButton cashButton = new RadioButton("Cash");
        cashButton.setToggleGroup(paymentGroup);
        cashButton.setSelected(true);

        RadioButton cardButton = new RadioButton("Card");
        cardButton.setToggleGroup(paymentGroup);

        Button confirmButton = new Button("Confirm Payment");
        Button backButton = new Button("Back to Order");

        confirmButton.setPrefWidth(200);
        backButton.setPrefWidth(200);

        Label resultLabel = new Label();
        resultLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: green;");

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(
            title,
            summary,
            totalLabel,
            paymentMethodLabel,
            cashButton,
            cardButton,
            confirmButton,
            resultLabel,
            backButton
        );

        Scene scene = new Scene(layout, 600, 500);

        confirmButton.setOnAction(e -> {
            RadioButton selected = (RadioButton) paymentGroup.getSelectedToggle();
            String paymentMethod = selected.getText();
            
            // Notify observers
            order.notifyObservers();
            
            // Save to database
            OrderDAO orderDAO = new OrderDAO();
            orderDAO.saveOrder(order);

            // Show success message
            resultLabel.setText("Payment successful via " + paymentMethod + "!\nOrder saved. Returning to dashboard...");
            
            System.out.println("Payment successful and order saved!");
            System.out.println("Order Summary: " + order.getOrderSummary());
            System.out.println("Total: £" + order.getTotal());

            // Delay before returning to dashboard
            new java.util.Timer().schedule(
                new java.util.TimerTask() {
                    @Override
                    public void run() {
                        javafx.application.Platform.runLater(() -> {
                            DashboardView dashboard = new DashboardView(stage);
                            stage.setScene(dashboard.getScene());
                        });
                    }
                },
                2000
            );
        });

        backButton.setOnAction(e -> {
            OrderView orderView = new OrderView(stage, order.getItems());
            stage.setScene(orderView.getScene());
        });

        return scene;
    }
}
