public abstract class Account implements AccountOperations {
    protected int accountId;
    protected String accountType;
    protected double balance;

    public Account(int accountId, String accountType, double initialBalance) {
        this.accountId = accountId;
        this.accountType = accountType;
        this.balance = initialBalance;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public abstract void displayBalance();

    @Override
    public String toString() {
        return "Account{" +
                "accountId=" + accountId +
                ", accountType='" + accountType + '\'' +
                ", balance=" + balance +
                '}';
    }
}
