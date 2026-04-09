import java.util.LinkedList;
import java.util.Queue;

public class BillManager {

    private Queue<String> bills = new LinkedList<>();

    public void addBill(String bill) {
        bills.add(bill);
        System.out.println("Added: " + bill);
    }

    public void processBill() {
        if (bills.isEmpty()) {
            System.out.println("No bills.");
        } else {
            System.out.println("Processing: " + bills.poll());
        }
    }

    public void showBills() {
        System.out.println("Queue: " + bills);
    }
}