public class Bank {
    private Customer[] customers;
    private int customerCount = 0;
    private final int maxAccountsPerCustomer;

    public Bank(int initialCapacity, int maxAccountsPerCustomer) {
        this.maxAccountsPerCustomer = maxAccountsPerCustomer;
        this.customers = new Customer[initialCapacity];
    }

    public synchronized boolean addCustomer(int id, String name, String email) {
        if (findCustomer(id) != null) {
            System.out.println("Customer already exists.");
            return false;
        }
        if (customerCount >= customers.length) {
            Customer[] temp = new Customer[customers.length * 2];
            System.arraycopy(customers, 0, temp, 0, customers.length);
            customers = temp;
        }
        customers[customerCount++] = new Customer(id, name, email, maxAccountsPerCustomer);
        System.out.println("Customer added successfully!");
        return true;
    }

    public synchronized boolean deleteCustomer(int id) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerId() == id) {
                for (int j = i; j < customerCount - 1; j++)
                    customers[j] = customers[j + 1];
                customers[--customerCount] = null;
                System.out.println("Customer deleted successfully!");
                return true;
            }
        }
        System.out.println("Customer not found!");
        return false;
    }

    public synchronized boolean updateCustomer(int id, String newName, String newEmail) {
        Customer c = findCustomer(id);
        if (c == null) {
            System.out.println("Customer not found!");
            return false;
        }
        c = new Customer(id, newName, newEmail, maxAccountsPerCustomer);
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerId() == id) {
                customers[i] = c;
                break;
            }
        }
        System.out.println("Customer updated successfully!");
        return true;
    }

    public synchronized boolean addAccount(int custId, int accId, String accType, double balance) {
        Customer c = findCustomer(custId);
        if (c == null) {
            System.out.println("Customer not found!");
            return false;
        }
        Account acc = accType.equalsIgnoreCase("savings") ? new SavingsAccount(accId, balance)
                : new CurrentAccount(accId, balance);
        c.addAccount(acc);
        System.out.println("Account added!");
        return true;
    }

    public synchronized boolean deleteAccount(int custId, int accId) {
        Customer c = findCustomer(custId);
        if (c == null) {
            System.out.println("Customer not found!");
            return false;
        }
        boolean deleted = c.deleteAccount(accId);
        System.out.println(deleted ? "Account deleted!" : "Account not found!");
        return deleted;
    }

    public synchronized boolean deposit(int custId, int accId, double amt) {
        Customer c = findCustomer(custId);
        if (c == null)
            return false;
        Account a = c.findAccount(accId);
        if (a == null)
            return false;
        a.deposit(amt);
        System.out.println("Deposited " + amt + " successfully!");
        return true;
    }

    public synchronized boolean withdraw(int custId, int accId, double amt) {
        Customer c = findCustomer(custId);
        if (c == null)
            return false;
        Account a = c.findAccount(accId);
        if (a == null)
            return false;
        boolean success = a.withdraw(amt);
        System.out.println(success ? "Withdrawal successful!" : "Insufficient funds!");
        return success;
    }

    public synchronized void displayAll() {
        System.out.println("\n==== Bank Customers ====");
        for (int i = 0; i < customerCount; i++) {
            System.out.println(customers[i]);
            customers[i].displayAccounts();
        }
        System.out.println("=======================");
    }

    private Customer findCustomer(int id) {
        for (int i = 0; i < customerCount; i++)
            if (customers[i].getCustomerId() == id)
                return customers[i];
        return null;
    }
}
