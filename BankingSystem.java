import java.util.Scanner;

class Account {
    String name;
    int accountNumber;
    double balance;

    void createAccount(String n, int accNo, double bal) {
        name = n;
        accountNumber = accNo;
        balance = bal;
        System.out.println("Account created successfully");
    }

    void showAccount() {
        if (name == null) {
            System.out.println("No account created");
            return;
        }

        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    void deposit(double amount) {
        if (name == null) {
            System.out.println("Create account first");
            return;
        }

        balance = balance + amount;
        System.out.println("Amount Deposited");
    }

    void withdraw(double amount) {
        if (name == null) {
            System.out.println("Create account first");
            return;
        }

        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class BankingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account a = new Account();

        int choice;

        do {
            System.out.println("\n1 Create Account");
            System.out.println("2 Show Account");
            System.out.println("3 Deposit");
            System.out.println("4 Withdraw");
            System.out.println("5 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1 -> {
                    sc.nextLine(); // clear buffer

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter account number: ");
                    int acc = sc.nextInt();

                    System.out.print("Enter balance: ");
                    double bal = sc.nextDouble();

                    a.createAccount(name, acc, bal);
                }

                case 2 -> a.showAccount();

                case 3 -> {
                    System.out.print("Enter amount: ");
                    double dep = sc.nextDouble();
                    a.deposit(dep);
                }

                case 4 -> {
                    System.out.print("Enter amount: ");
                    double wd = sc.nextDouble();
                    a.withdraw(wd);
                }

                case 5 -> System.out.println("Thank you");

                default -> System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}