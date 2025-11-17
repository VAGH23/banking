import java.util.Scanner;

public class BankMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank(10, 5);

        boolean exit = false;
        while (!exit) {
            printMenu();
            System.out.print("Choose: ");
            int choice = safeInt(sc);

            switch (choice) {
                case 1:
                    System.out.print("Customer ID: ");
                    int cid = safeInt(sc);
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    Thread t1 = new Thread(() -> bank.addCustomer(cid, name, email));
                    t1.start();
                    joinThread(t1);
                    break;

                case 2:
                    System.out.print("Customer ID to delete: ");
                    int did = safeInt(sc);
                    Thread t2 = new Thread(() -> bank.deleteCustomer(did));
                    t2.start();
                    joinThread(t2);
                    break;

                case 3:
                    System.out.print("Customer ID: ");
                    int uid = safeInt(sc);
                    System.out.print("New name: ");
                    String nname = sc.nextLine();
                    System.out.print("New email: ");
                    String nemail = sc.nextLine();
                    Thread t3 = new Thread(() -> bank.updateCustomer(uid, nname, nemail));
                    t3.start();
                    joinThread(t3);
                    break;

                case 4:
                    System.out.print("Customer ID: ");
                    int acid = safeInt(sc);
                    System.out.print("Account ID: ");
                    int accid = safeInt(sc);
                    System.out.print("Type (Savings/Current): ");
                    String type = sc.nextLine();
                    System.out.print("Initial Balance: ");
                    double bal = safeDouble(sc);
                    Thread t4 = new Thread(() -> bank.addAccount(acid, accid, type, bal));
                    t4.start();
                    joinThread(t4);
                    break;

                case 5:
                    System.out.print("Customer ID: ");
                    int dcid = safeInt(sc);
                    System.out.print("Account ID: ");
                    int dacid = safeInt(sc);
                    Thread t5 = new Thread(() -> bank.deleteAccount(dcid, dacid));
                    t5.start();
                    joinThread(t5);
                    break;

                case 6:
                    System.out.print("Customer ID: ");
                    int depCid = safeInt(sc);
                    System.out.print("Account ID: ");
                    int depAccId = safeInt(sc);
                    System.out.print("Amount: ");
                    double depAmt = safeDouble(sc);
                    Thread t6 = new Thread(() -> bank.deposit(depCid, depAccId, depAmt));
                    t6.start();
                    joinThread(t6);
                    break;

                case 7:
                    System.out.print("Customer ID: ");
                    int widCid = safeInt(sc);
                    System.out.print("Account ID: ");
                    int widAccId = safeInt(sc);
                    System.out.print("Amount: ");
                    double widAmt = safeDouble(sc);
                    Thread t7 = new Thread(() -> bank.withdraw(widCid, widAccId, widAmt));
                    t7.start();
                    joinThread(t7);
                    break;

                case 8:
                    Thread t8 = new Thread(bank::displayAll);
                    t8.start();
                    joinThread(t8);
                    break;

                case 9:
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
        System.out.println("Exiting Banking System...");
    }

    private static void printMenu() {
        System.out.println("\n========= Banking Menu =========");
        System.out.println("1. Add Customer");
        System.out.println("2. Delete Customer");
        System.out.println("3. Update Customer");
        System.out.println("4. Add Account");
        System.out.println("5. Delete Account");
        System.out.println("6. Deposit");
        System.out.println("7. Withdraw");
        System.out.println("8. Display All");
        System.out.println("9. Exit");
        System.out.println("================================");
    }

    private static void joinThread(Thread t) {
        try {
            t.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static int safeInt(Scanner sc) {
        while (true) {
            String s = sc.nextLine();
            try {
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter valid number: ");
            }
        }
    }

    private static double safeDouble(Scanner sc) {
        while (true) {
            String s = sc.nextLine();
            try {
                return Double.parseDouble(s.trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter valid amount: ");
            }
        }
    }
}
