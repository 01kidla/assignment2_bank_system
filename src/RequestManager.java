import java.util.LinkedList;
import java.util.Queue;

public class RequestManager {

    private Queue<BankAccount> requests = new LinkedList<>();
    private int id = 100;

    public void addRequest(String name) {
        requests.add(new BankAccount(id++, name, 0));
        System.out.println("Request added!");
    }

    public BankAccount processRequest() {
        if (requests.isEmpty()) {
            System.out.println("No requests.");
            return null;
        }

        return requests.poll();
    }

    public void showRequests() {
        if (requests.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        for (BankAccount acc : requests) {
            System.out.println(acc.getUsername());
        }
    }
}
