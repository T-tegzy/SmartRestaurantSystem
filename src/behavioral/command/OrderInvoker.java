package behavioral.command;

public class OrderInvoker {

    public void executeCommand(OrderCommand command) {
        if (command != null) {
            command.execute();
        } else {
            System.out.println("No command set.");
        }
    }
}
