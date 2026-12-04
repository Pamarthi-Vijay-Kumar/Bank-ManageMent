import java.util.ArrayList;

public class Bank {
    private final ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        if (findAccount(account.getAccountNumber()) != null) {
            System.out.println("An account with this number already exists.");
            return;
        }
        accounts.add(account);
        System.out.println("Account created successfully.");
    }

    public Account findAccount(long accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        for (Account account : accounts) {
            System.out.println("------------------------------");
            account.displayDetails();
        }
    }

    public void addInterestToAllAccounts() {
        for (Account account : accounts) {
            account.calculateInterest();
        }
    }
}
