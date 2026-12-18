import java.util.Scanner;

public class BankingApp {

    private BankAccount account;
    private Scanner sc;

    //!Constructor
    public BankingApp() {

        //@Demo account and PIN
        account = new BankAccount(1001, "Joshitha", "1234");

        sc = new Scanner(System.in);
    }

    //!Start banking application
    public void start() {

        System.out.println("===== BANK LOGIN =====");

        //@PIN authentication
        boolean authenticated = false;

        for (int attempt = 1; attempt <= 3; attempt++) {

            System.out.print("Enter your PIN: ");
            String enteredPin = sc.nextLine();

            if (account.verifyPin(enteredPin)) {
                System.out.println("Login successful!");
                authenticated = true;
                break;
            } else {
                System.out.println("Incorrect PIN!");

                if (attempt < 3) {
                    System.out.println(
                        "Attempts remaining: " + (3 - attempt)
                    );
                }
            }
        }

        if (!authenticated) {

            System.out.println("Maximum attempts reached. Access denied!");
            return;
        }

        //@Banking menu
        int choice = 0;

        do {

            System.out.println("\n===== BANKING APPLICATION =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    double depositAmount =
                        readDouble("Enter amount to deposit: ");

                    account.deposit(depositAmount);
                    break;

                case 2:
                    double withdrawAmount =
                        readDouble("Enter amount to withdraw: ");

                    account.withdraw(withdrawAmount);
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    account.showTransactionHistory();
                    break;

                case 5:
                    System.out.println(
                        "Thank you for using our Banking Application!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice! Please select 1-5."
                    );
            }

        } while (choice != 5);
    }

    //@Read integer safely
    private int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a valid number."
                );
            }
        }
    }

    //@Read decimal number safely
    private double readDouble(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a valid amount."
                );
            }
        }
    }
}
