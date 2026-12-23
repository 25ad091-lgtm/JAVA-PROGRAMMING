
import java.util.Scanner;

class Bank {

    // Static Variables
    static String bankName;
    static int totalAccounts = 0;

    // Instance Variables
    String customerName;
    int accountNumber;
    double balance;

    // Static 
    static {
        bankName = "Indian Bank";
        System.out.println("Welcome to " + bankName);
    }

    // Constructor
    Bank(String name, int accNo, double bal) {
        customerName = name;
        accountNumber = accNo;
        balance = bal;
        totalAccounts++;
    }

    // Static Method 1
    static void displayBankName() {
        System.out.println("Bank Name: " + bankName);
    }

    // Static Method 2
    static void displayTotalAccounts() {
        System.out.println("Total Accounts: " + totalAccounts);
    }

    // Normal Method - Deposit
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited Successfully!");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    // Normal Method - Withdraw
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn Successfully!");
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    // Normal Method - Check Balance
    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Display Customer Details
    void displayDetails() {
        System.out.println("\nCustomer Name: " + customerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Getting Customer Details
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        // Creating Object
        Bank b1 = new Bank(name, accNo, bal);

        int choice;

        do {
            System.out.println("\n----- BANKING MENU -----");
            System.out.println("1. Display Bank Details");
            System.out.println("2. Display Customer Details");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Total Accounts");
            System.out.println("7. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Bank.displayBankName();
                    break;

                case 2:
                    b1.displayDetails();
                    break;

                case 3:
                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();
                    b1.deposit(depositAmount);
                    break;

                case 4:
                    System.out.print("Enter Withdraw Amount: ");
                    double withdrawAmount = sc.nextDouble();
                    b1.withdraw(withdrawAmount);
                    break;

                case 5:
                    b1.checkBalance();
                    break;

                case 6:
                    Bank.displayTotalAccounts();
                    break;

                case 7:
                    System.out.println("Thank You for Using Indian Bank!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 7);

        sc.close();
    }
}