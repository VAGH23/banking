public class SavingsAccount extends Account {
    private double interestRate = 3.5; // default interest %

    public SavingsAccount(int accountId, double initialBalance) {
        super(accountId, "Savings", initialBalance);
    }

    @Override
    public synchronized void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    @Override
    public synchronized boolean withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void addInterest() {
        balance += (balance * interestRate / 100);
    }

    @Override
    public void displayBalance() {
        System.out.println("Savings Account ID: " + accountId + " | Balance: " + balance);
    }
}
