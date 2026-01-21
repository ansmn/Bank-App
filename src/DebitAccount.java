//

public class DebitAccount extends Account{
    public DebitAccount (Customer owner) {
        super(owner);
    }

    @Override
    public boolean withdraw (double amount) {
        if (amount <= 0) {
            return false;
        }
        else if (getBalance() < amount) {
            return false;
        }
        else {
            setBalance(getBalance() - amount);
            return true;
        }
    }
}