public class SavingsAccount extends Account {
    private static final double INTEREST_RATE = 0.04;

    public SavingsAccount(long accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        validateAmount(amount);
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance in savings account.");
        }
        balance -= amount;
        System.out.println("Savings withdrawal successful. New balance: " + balance);
    }

    @Override
    public void calculateInterest() {
        double interest = balance * INTEREST_RATE;
        balance += interest;
        System.out.println("Savings interest added: " + interest);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}
