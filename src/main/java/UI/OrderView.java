package UI;

import behavioral.command.CancelOrderCommand;
import behavioral.strategy.DiscountStrategy;
import behavioral.strategy.NoDiscount;
import behavioral.strategy.PercentageDiscount;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.MenuItem;

public class OrderView {

    private final Stage stage;
    private final java.util.List<MenuItem> selectedItems;

    public OrderView(Stage stage, java.util.List<MenuItem> selectedItems) {
        this.stage = stage;
        this.selectedItems = selectedItems;
    }

    public Scene getScene() {

        Label title = new Label("Review Your Order");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        ListView<String> orderList = new ListView<>();
        int subtotal = 0;
        
        for (MenuItem item : selectedItems) {
            orderList.getItems().add(item.getName() + " - £" + item.getPrice());
            subtotal += item.getPrice();
        }
        
        Label subtotalLabel = new Label("Subtotal: £" + subtotal);
        subtotalLabel.setStyle("-fx-font-size: 14px;");
        
        // Discount checkbox
        CheckBox discountCheckBox = new CheckBox("Apply 10% Discount");
        discountCheckBox.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        
        Label totalLabel = new Label("Total: £" + subtotal);
        totalLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        // Update total when discount checkbox changes
        final int finalSubtotal = subtotal;
        discountCheckBox.setOnAction(e -> {
            int total;
            if (discountCheckBox.isSelected()) {
                total = finalSubtotal - (finalSubtotal * 10 / 100);
            } else {
                total = finalSubtotal;
            }
            totalLabel.setText("Total: £" + total);
        });

        Button confirmButton = new Button("Proceed to Payment");
        Button backButton = new Button("Back to Menu");
        Button cancelButton = new Button("Cancel Order");

        confirmButton.setPrefWidth(200);
        backButton.setPrefWidth(200);
        cancelButton.setPrefWidth(200);
        cancelButton.setStyle("-fx-background-color: #ff6b6b; -fx-text-fill: white;");

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(title, orderList, subtotalLabel, discountCheckBox, totalLabel, confirmButton, backButton, cancelButton);

        Scene scene = new Scene(layout, 600, 500);

        confirmButton.setOnAction(e -> {
            // Create Order object
            model.Order order = new model.Order();
            for (MenuItem item : selectedItems) {
                order.addItem(item);
            }
            
            // Apply discount
            DiscountStrategy discount = discountCheckBox.isSelected()
                ? new PercentageDiscount(10)
                : new NoDiscount();
            order.applyDiscount(discount);
            
            // Add observers
            order.addObserver(new behavioral.observer.KitchenDisplay());
            order.addObserver(new behavioral.observer.BillingSystem());
            
            PaymentView paymentView = new PaymentView(stage, order);
            stage.setScene(paymentView.getScene());
        });

        backButton.setOnAction(e -> {
            MenuView menu = new MenuView(stage);
            stage.setScene(menu.getScene());
        });

        cancelButton.setOnAction(e -> {
            CancelOrderCommand cancelCommand = new CancelOrderCommand();
            cancelCommand.execute();
            
            DashboardView dashboard = new DashboardView(stage);
            stage.setScene(dashboard.getScene());
        });

        return scene;
    }
}