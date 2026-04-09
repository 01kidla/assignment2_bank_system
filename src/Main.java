import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AccountManager accountManager = new AccountManager();
        TransactionManager transactionManager = new TransactionManager();
        BillManager billManager = new BillManager();
        RequestManager requestManager = new RequestManager();

        // ARRAY (Task 6)
        BankAccount[] array = {
                new BankAccount(1, "Ali", 150000),
                new BankAccount(2, "Sara", 220000),
                new BankAccount(3, "John", 300000)
        };

        System.out.println("=== ARRAY ===");
        for (BankAccount acc : array) {
            acc.show();
        }

        while (true) {
            System.out.println("\n1 Bank");
            System.out.println("2 ATM");
            System.out.println("3 Admin");
            System.out.println("4 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.println("1 Add Account");
                    System.out.println("2 Deposit");
                    System.out.println("3 Withdraw");
                    System.out.println("4 Request Account");

                    int ch = sc.nextInt();

                    if (ch == 1) {
                        System.out.print("Name: ");
                        String name = sc.next();
                        System.out.print("Balance: ");
                        double b = sc.nextDouble();
                        accountManager.addAccount(name, b);
                    }

                    if (ch == 2) {
                        System.out.print("Name: ");
                        String name = sc.next();
                        System.out.print("Amount: ");
                        double a = sc.nextDouble();
                        accountManager.deposit(name, a);
                        transactionManager.add("Deposit " + a);
                    }

                    if (ch == 3) {
                        System.out.print("Name: ");
                        String name = sc.next();
                        System.out.print("Amount: ");
                        double a = sc.nextDouble();
                        accountManager.withdraw(name, a);
                        transactionManager.add("Withdraw " + a);
                    }

                    if (ch == 4) {
                        System.out.print("Name: ");
                        String name = sc.next();
                        requestManager.addRequest(name);
                    }
                }

                case 2 -> {
                    System.out.print("Name: ");
                    String name = sc.next();

                    BankAccount acc = accountManager.find(name);

                    if (acc != null) {
                        System.out.println("Balance: " + acc.getBalance());
                    } else {
                        System.out.println("Not found!");
                    }
                }

                case 3 -> {
                    System.out.println("1 Process Request");
                    System.out.println("2 Show Requests");
                    System.out.println("3 Bills");
                    System.out.println("4 History");

                    int ch = sc.nextInt();

                    if (ch == 1) {
                        BankAccount acc = requestManager.processRequest();
                        if (acc != null) {
                            accountManager.addFromRequest(acc);
                        }
                    }

                    if (ch == 2) {
                        requestManager.showRequests();
                    }

                    if (ch == 3) {
                        System.out.println("1 Add Bill");
                        System.out.println("2 Process Bill");

                        int b = sc.nextInt();

                        if (b == 1) {
                            System.out.print("Bill: ");
                            billManager.addBill(sc.next());
                        } else {
                            billManager.processBill();
                        }
                    }

                    if (ch == 4) {
                        transactionManager.showLast();
                        transactionManager.undo();
                    }
                }

                case 4 -> {
                    System.out.println("Exit...");
                    return;
                }
            }
        }
    }
}