package bank_account;

public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String holder, double openingBalance) {
        accountHolder = holder;
        if (openingBalance >= 0) {
            balance = openingBalance;
        } else {
            balance = 0.0;
        }
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String newHolder) {
        accountHolder = newHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: £" + amount);
        } else {
            System.out.println("Error: Deposit amount must be positive.");
        }
    }
}

class Driver {
    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount("Basu", 100.00);
        System.out.println("Account Holder: " + myAccount.getAccountHolder());
        System.out.println("Opening Balance: £" + myAccount.getBalance());

        // Valid deposit
        myAccount.deposit(50.00);

        // Invalid deposit (rejected)
        myAccount.deposit(-10.00);

        // Print final balance (should be 150.0)
        System.out.println("Final Balance: £" + myAccount.getBalance());
    }
}
