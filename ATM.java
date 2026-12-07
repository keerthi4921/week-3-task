
import java.util.Scanner;

class ATMAccount {

    private long accountNumber;
    private int pin;
    private double balance;

    ATMAccount(long accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    boolean verifyPin(int enteredPin) {
        return this.pin == enteredPin;
    }

    void withdraw(double amount, int enteredPin) {

        if (!verifyPin(enteredPin)) {
            System.out.println("Invalid PIN!");
        } 
        else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } 
        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } 
        else {
            balance = balance - amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Please collect your cash.");
        }
    }

    void balanceEnquiry(int enteredPin) {

        if (!verifyPin(enteredPin)) {
            System.out.println("Invalid PIN!");
        } 
        else {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Available Balance: " + balance);
        }
    }
}

public class ATM {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATMAccount account = new ATMAccount(123456789, 1234, 10000);

        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        if (!account.verifyPin(enteredPin)) {
            System.out.println("Invalid PIN! Transaction cancelled.");
        } 
        else {

            int choice;

            do {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Cash Withdrawal");
                System.out.println("2. Balance Enquiry");
                System.out.println("3. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter withdrawal amount: ");
                        double amount = sc.nextDouble();
                        account.withdraw(amount, enteredPin);
                        break;

                    case 2:
                        account.balanceEnquiry(enteredPin);
                        break;

                    case 3:
                        System.out.println("Thank you for using ATM!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 3);
        }

        sc.close();
    }
}
