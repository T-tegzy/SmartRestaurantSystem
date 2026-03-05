package behavioral.command;

public class CancelOrderCommand implements OrderCommand {

    @Override
    public void execute() {
        System.out.println("Order has been cancelled.");
    }
}
