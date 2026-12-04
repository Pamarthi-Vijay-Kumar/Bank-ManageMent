public abstract class Account implements TransactionOperations {
    private final long accountNumber;
    private final String holderName;
    protected double balance;

    public Account(long accountNumber, String holderName, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public void deposit(double amount) {
        validateAmount(amount);
        balance += amount;
        System.out.println("Deposit successful. New balance: " + balance);
    }

    public void deposit(double amount, String description) {
        System.out.println("Transaction: " + description);
        deposit(amount);
    }

    protected void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    public abstract void calculateInterest();

    public abstract String getAccountType();

    public void displayDetails() {
        System.out.println("Account number : " + accountNumber);
        System.out.println("Holder name    : " + holderName);
        System.out.println("Account type   : " + getAccountType());
        System.out.println("Balance        : " + balance);
    }
}
