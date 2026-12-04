import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();
        boolean running = true;

        while (running) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create savings account");
            System.out.println("2. Create current account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Display account");
            System.out.println("6. Display all accounts");
            System.out.println("7. Calculate interest");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt(scanner);

            try {
                switch (choice) {
                    case 1:
                    case 2:
                        System.out.print("Enter account number: ");
                        long number = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Enter account holder name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter opening balance: ");
                        double openingBalance = scanner.nextDouble();

                        Account account = (choice == 1)
                                ? new SavingsAccount(number, name, openingBalance)
                                : new CurrentAccount(number, name, openingBalance);

                        bank.addAccount(account);
                        break;

                    case 3:
                    case 4:
                        System.out.print("Enter account number: ");
                        long transactionNumber = scanner.nextLong();

                        Account selected = bank.findAccount(transactionNumber);
                        if (selected == null) {
                            System.out.println("Account not found.");
                            break;
                        }

                        System.out.print("Enter amount: ");
                        double amount = scanner.nextDouble();

                        if (choice == 3) {
                            selected.deposit(amount);
                        } else {
                            selected.withdraw(amount);
                        }
                        break;

                    case 5:
                        System.out.print("Enter account number: ");
                        Account found = bank.findAccount(scanner.nextLong());
                        if (found == null) {
                            System.out.println("Account not found.");
                        } else {
                            found.displayDetails();
                        }
                        break;

                    case 6:
                        bank.displayAllAccounts();
                        break;

                    case 7:
                        bank.addInterestToAllAccounts();
                        break;

                    case 0:
                        running = false;
                        System.out.println("Thank you for using the Bank Management System.");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (InsufficientBalanceException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter the expected data type.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Could Please enter a valid number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
