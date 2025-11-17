public class CurrentAccount extends Account {
    private double overdraftLimit = 500.0;

    public CurrentAccount(int accountId, double initialBalance) {
        super(accountId, "Current", initialBalance);
    }

    @Override
    public synchronized void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    @Override
    public synchronized boolean withdraw(double amount) {
        if (amount <= 0)
            return false;
        if (balance - amount >= -overdraftLimit) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public void displayBalance() {
        System.out.println("Current Account ID: " + accountId + " | Balance: " + balance);
    }
}
