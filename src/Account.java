//
public abstract class Account {
    private String accountNumber;
    protected double balance;
    private Customer owner;
    private static int counter = 1;

    public Account(Customer owner) {
        this.accountNumber = String.valueOf(counter++);
        this.balance = 0;
        this.owner = owner;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    public double getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }

    public boolean deposit (double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public abstract boolean withdraw (double amount);

    public boolean transfer (Account to, double amount) {
        if (withdraw(amount)) {
            return to.deposit(amount);
        }
        else {
            return false;
        }
    }
}
