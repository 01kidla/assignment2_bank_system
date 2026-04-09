import java.util.LinkedList;

public class AccountManager {

    private LinkedList<BankAccount> accounts = new LinkedList<>();
    private int id = 1;

    public void addAccount(String name, double balance) {
        accounts.add(new BankAccount(id++, name, balance));
        System.out.println("Account added!");
    }

    public void showAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts.");
            return;
        }

        for (BankAccount acc : accounts) {
            acc.show();
        }
    }

    public BankAccount find(String name) {
        for (BankAccount acc : accounts) {
            if (acc.getUsername().equalsIgnoreCase(name)) {
                return acc;
            }
        }
        return null;
    }

    public void deposit(String name, double amount) {
        BankAccount acc = find(name);

        if (acc != null) {
            acc.deposit(amount);
            System.out.println("New balance: " + acc.getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }

    public void withdraw(String name, double amount) {
        BankAccount acc = find(name);

        if (acc != null) {
            if (acc.withdraw(amount)) {
                System.out.println("New balance: " + acc.getBalance());
            } else {
                System.out.println("Not enough money!");
            }
        } else {
            System.out.println("Account not found!");
        }
    }

    public void addFromRequest(BankAccount acc) {
        accounts.add(acc);
        System.out.println("Account created: " + acc.getUsername());
    }
}