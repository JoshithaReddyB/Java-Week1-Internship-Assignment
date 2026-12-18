import java.util.ArrayList;

public class BankAccount {

    private int accountNumber;
    private String accountHolder;
    private double balance;
    private String pin;

    private ArrayList<String> transactions;

    //!Constructor
    public BankAccount(int accountNumber, String accountHolder, String pin) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.pin = pin;
        this.balance = 0.0;

        transactions = new ArrayList<>();
    }

    //!Verify PIN
    public boolean verifyPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    //!Deposit money
    public void deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Deposit amount must be positive!");
        } else {
            balance = balance + amount;
            transactions.add("Deposited: Rs. " + amount);
            System.out.println("Amount deposited successfully!");
        }
    }

    //!Withdraw money
    public void withdraw(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance = balance - amount;
            transactions.add("Withdrawn: Rs. " + amount);
            System.out.println("Amount withdrawn successfully!");
        }
    }

    //!Check balance
    public void checkBalance() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: Rs. " + balance);
    }

    //!Display transaction history
    public void showTransactionHistory() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (int i = 0; i < transactions.size(); i++) {
                System.out.println(
                    (i + 1) + ". " + transactions.get(i)
                );
            }
        }
    }
}