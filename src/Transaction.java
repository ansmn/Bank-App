//
//
import java.time.LocalDateTime;

public class Transaction {
    public enum Type {
        DEPOSIT, WITHDRAW, TRANSFER
    };

    private Type type;
    private double amount;
    private String fromAccountNumber;
    private String toAccountNumber;
    private LocalDateTime timestamp;
    private boolean success;
    private String message;

    public Transaction(Type type, double amount, String fromAccountNumber, String toAccountNumber, boolean success, String message) {
        this.type = type;
        this.amount = amount;
        this.fromAccountNumber = fromAccountNumber;
        this.toAccountNumber = toAccountNumber;
        this.timestamp = LocalDateTime.now();
        this.success = success;
        this.message = message;
    }

    @Override
    public  String toString() {
        return String.format("[%s] %s: %.2f | From: %s | To: %s | Success: %s | Message: %s",
                timestamp, type, amount,
                fromAccountNumber != null ? fromAccountNumber : "N/A",
                toAccountNumber != null ? toAccountNumber : "N/A",
                success, message);
    }

    public boolean getSuccess () {
        return success;
    }

}