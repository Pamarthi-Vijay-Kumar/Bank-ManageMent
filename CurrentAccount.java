public class CurrentAccount extends Account {
    private static final double OVERDRAFT_LIMIT = 5000.0;

    public CurrentAccount(long accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        validateAmount(amount);
        if (amount > balance + OVERDRAFT_LIMIT) {
            throw new InsufficientBalanceException("Overdraft limit exceeded.");
        }
        balance -= amount;
        System.out.println("Current withdrawal successful. New balance: " + balance);
    }

    @Override
    public void calculateInterest() {
        System.out.println("No interest is provided for current accounts.");
    }

    @Override
    public String getAccountType() {
        return "Current";
    }
}
