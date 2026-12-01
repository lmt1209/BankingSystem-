
import java.math.BigDecimal;
import java.util.Scanner;

public class BankingSystem {

    
    static class Account {

        private String accountName;
        private BigDecimal balance;

        public Account(String accountName, BigDecimal balance) {
            this.accountName = accountName;
            this.balance = balance;
        }

        public String getAccountName() {
            return accountName;
        }

        public BigDecimal getBalance() {
            return balance;
        }

        public void deposit(BigDecimal amount) {
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(
                    "Deposit amount must be greater than zero."
                );
            }

            balance = balance.add(amount);
        }

        public boolean withdraw(BigDecimal amount) {
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(
                    "Withdrawal amount must be greater than zero."
                );
            }

            if (amount.compareTo(balance) > 0) {
                return false;
            }

            balance = balance.subtract(amount);
            return true;
        }
    }

    
    public static void display(Account account) {
        System.out.println("\nAccount Name: " + account.getAccountName());
        System.out.println("Balance: " + account.getBalance());
    }

    // Reads and validates a monetary amount
    public static BigDecimal readAmount(Scanner sc) {
        while (true) {
            System.out.print("Enter amount: ");
            String input = sc.nextLine();

            try {
                BigDecimal amount = new BigDecimal(input);

                if (amount.scale() > 2) {
                    System.out.println(
                        "Invalid amount. Only two decimal places are allowed."
                    );
                    continue;
                }

                return amount;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account = new Account(
            "John",
            new BigDecimal("1000.00")
        );

        int choice = 0;

        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Display Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            String input = sc.nextLine();

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    display(account);
                    break;

                case 2:
                    try {
                        BigDecimal depositAmount = readAmount(sc);
                        account.deposit(depositAmount);

                        System.out.println("Deposit successful!");
                        System.out.println(
                            "New Balance: " + account.getBalance()
                        );

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        BigDecimal withdrawAmount = readAmount(sc);

                        if (account.withdraw(withdrawAmount)) {
                            System.out.println("Withdrawal successful!");
                            System.out.println(
                                "New Balance: " + account.getBalance()
                            );
                        } else {
                            System.out.println("Insufficient balance.");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Thank you for banking!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}
