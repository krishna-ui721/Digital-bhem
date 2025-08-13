import java.util.*;

class Account {
    private final String userId;
    private final String userPin;
    private double balance;
    private final List<String> transactionHistory;

    public Account(String userId, String userPin, double initialBalance) {
        this.userId = userId;
        this.userPin = userPin;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }

    public boolean validateLogin(String id, String pin) {
        return this.userId.equals(id) && this.userPin.equals(pin);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited ₹" + amount);
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }
        balance -= amount;
        transactionHistory.add("Withdrew ₹" + amount);
        return true;
    }

    public boolean transfer(Account receiver, double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }
        balance -= amount;
        receiver.balance += amount;
        transactionHistory.add("Transferred ₹" + amount + " to " + receiver.userId);
        receiver.transactionHistory.add("Received ₹" + amount + " from " + this.userId);
        return true;
    }

    public void printTransactionHistory() {
        System.out.println("\n--- Transaction History ---");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            transactionHistory.forEach(System.out::println);
        }
    }

    public double getBalance() {
        return balance;
    }
}

class ATM {
    private final Map<String, Account> accounts = new HashMap<>();
    private final Scanner sc = new Scanner(System.in);
    private Account currentAccount;

    public ATM() {
        // Sample accounts
        accounts.put("user1", new Account("user1", "1234", 5000));
        accounts.put("user2", new Account("user2", "4321", 3000));
    }

    public void start() {
        System.out.println("----- Welcome to ATM -----");
        System.out.print("Enter User ID: ");
        String userId = sc.nextLine().trim();
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine().trim();

        Account acc = accounts.get(userId);
        if (acc != null && acc.validateLogin(userId, pin)) {
            currentAccount = acc;
            System.out.println("Login Successful!");
            menu();
        } else {
            System.out.println("Invalid User ID or PIN.");
        }
    }

    private void menu() {
        while (true) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. View Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. View Balance");
            System.out.println("6. Quit");
            System.out.print("Choose an option: ");

            String input = sc.nextLine().trim();
            switch (input) {
                case "1":
                    currentAccount.printTransactionHistory();
                    break;
                case "2":
                    System.out.print("Enter amount to withdraw: ");
                    double wAmount = readDouble();
                    currentAccount.withdraw(wAmount);
                    break;
                case "3":
                    System.out.print("Enter amount to deposit: ");
                    double dAmount = readDouble();
                    currentAccount.deposit(dAmount);
                    break;
                case "4":
                    System.out.print("Enter receiver User ID: ");
                    String receiverId = sc.nextLine().trim();
                    Account receiver = accounts.get(receiverId);
                    if (receiver == null) {
                        System.out.println("Receiver not found.");
                        break;
                    }
                    System.out.print("Enter amount to transfer: ");
                    double tAmount = readDouble();
                    if (currentAccount.transfer(receiver, tAmount)) {
                        System.out.println("Transfer Successful.");
                    }
                    break;
                case "5":
                    System.out.println("Current Balance: ₹" + currentAccount.getBalance());
                    break;
                case "6":
                    System.out.println("Thank you for using the ATM!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a valid number: ");
            }
        }
    }
}

public class ATMInterface {
    public static void main(String[] args) {
        new ATM().start();
    }
}