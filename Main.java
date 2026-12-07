
class BankAccount {

    long accountNumber;
    String accountHolderName;
    double balance;


    BankAccount(long accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Available Balance: " + balance);
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {

    
        BankAccount b1 = new BankAccount(101, "Keerthi", 5000);
        BankAccount b2 = new BankAccount(102, "Siri", 10000);

        b1.deposit(2000);
        b1.withdraw(1500);
        b1.displayBalance();

    
        b2.deposit(3000);
        b2.withdraw(15000);
        b2.displayBalance();
    }
}
