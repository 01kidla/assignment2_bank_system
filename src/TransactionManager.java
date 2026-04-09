import java.util.Stack;

public class TransactionManager {

    private Stack<String> history = new Stack<>();

    public void add(String action) {
        history.push(action);
    }

    public void showLast() {
        if (history.isEmpty()) {
            System.out.println("No transactions.");
        } else {
            System.out.println("Last: " + history.peek());
        }
    }

    public void undo() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo.");
        } else {
            System.out.println("Undo → " + history.pop());
        }
    }
}