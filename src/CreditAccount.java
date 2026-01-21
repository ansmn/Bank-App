//

public class CreditAccount extends Account{
    private double creditLimit;

    public CreditAccount(Customer owner, double creditLimit) {
        super (owner);
        this.creditLimit = creditLimit;
    }

    public void setCreditLimit(double creditLimit) {
        this.creditLimit = creditLimit;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        else if (this.getBalance() - amount < -creditLimit) {
            return false;
        }
        else {
            balance -= amount;
            return true;
        }
    }
}