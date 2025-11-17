public class Customer {
    private int customerId;
    private String name;
    private String email;
    private Account[] accounts;
    private int accountCount = 0;

    public Customer(int customerId, String name, String email, int maxAccounts) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.accounts = new Account[maxAccounts]; // acts as an ArrayList
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public synchronized boolean addAccount(Account account) {
        if (accountCount >= accounts.length) {
            // dynamically resize array like ArrayList
            Account[] temp = new Account[accounts.length * 2];
            System.arraycopy(accounts, 0, temp, 0, accounts.length);
            accounts = temp;
        }
        accounts[accountCount++] = account;
        return true;
    }

    public synchronized boolean deleteAccount(int accountId) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountId() == accountId) {
                for (int j = i; j < accountCount - 1; j++)
                    accounts[j] = accounts[j + 1];
                accounts[--accountCount] = null;
                return true;
            }
        }
        return false;
    }

    public synchronized Account findAccount(int accountId) {
        for (int i = 0; i < accountCount; i++)
            if (accounts[i].getAccountId() == accountId)
                return accounts[i];
        return null;
    }

    public synchronized void displayAccounts() {
        for (int i = 0; i < accountCount; i++)
            accounts[i].displayBalance();
    }

    @Override
    public String toString() {
        return "Customer{id=" + customerId + ", name='" + name + "', email='" + email + "'}";
    }
}
