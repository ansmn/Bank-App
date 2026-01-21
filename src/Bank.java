//

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Customer> customers;
    private List<Account> accounts;
    private List<Transaction> transactions;

    public Bank() {
        customers = new ArrayList<>();
        accounts = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public Customer createCustomer(String fullName) {
        Customer customer = new Customer(fullName);
        customers.add(customer);
        return customer;
    }

    public Account openDebitAccount(Customer owner) {
        Account account = new DebitAccount(owner);
        accounts.add(account);
        return account;
    }

    public Account openCreditAccount (Customer owner, double creditLimit) {
        Account account = new CreditAccount(owner, creditLimit);
        accounts.add(account);
        return account;
    }

    public Account findAccount (String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public boolean deposit (String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            transactions.add(new Transaction(Transaction.Type.DEPOSIT, amount, null, accountNumber, false, "Аккаунт не найден"));
            System.out.println("Аккаунт не найден");
            return false;
        }
        boolean result = account.deposit(amount);
        String message = result ? "OK\nБаланс (руб): " + account.getBalance():"Некорректная сумма";
        System.out.println(message);
        transactions.add(new Transaction(Transaction.Type.DEPOSIT, amount, null, accountNumber, result, result?"OK":"Неккоректная сумма"));
        return result;
    }

    public boolean withdraw (String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            transactions.add(new Transaction(Transaction.Type.WITHDRAW, amount, null, accountNumber, false, "Аккаунт не найден"));
            System.out.println("Аккаунт не найден");
            return false;
        }
        boolean result = account.withdraw(amount);
        String message = result ? "OK\nБаланс (руб): " + account.getBalance():"Некорректная сумма";
        System.out.println(message);
        transactions.add(new Transaction(Transaction.Type.WITHDRAW, amount, null, accountNumber, result, result?"OK":"Неккоректная сумма"));
        return result;
    }

    public boolean transfer (String from, String to, double amount) {
        Account fromAcc = findAccount(from);
        Account toAcc = findAccount(to);
        if (fromAcc == null || toAcc == null) {
            transactions.add(new Transaction(Transaction.Type.TRANSFER, amount, from, to, false, "Аккаунт не найден"));
            return false;
        }
        boolean result = fromAcc.transfer(toAcc, amount);
        transactions.add(new Transaction(Transaction.Type.TRANSFER, amount, from, to, result, result?"OK":"Неккоректная сумма"));
        return result;
    }

    void printCustomerAccounts (int customerId) {
        System.out.println("Счета клиента c ID " + customerId + ":");
        for (Account account : accounts) {
            if (account.getOwner().getId() == customerId) {
                String type = account instanceof DebitAccount? "Debit" : "Credit";
                System.out.print("Счет №: " + account.getAccountNumber());
                System.out.print(", тип: " + type);
                System.out.print(", баланс: " + account.getBalance() + "\n");
            }
        }
    }

    void printTransactions () {
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    void printReport () {
        int debitAccCount = 0;
        double debitBalance = 0;
        int creditAccCount = 0;
        double creditBalance = 0;
        int successCount = 0;
        int failCount = 0;

        System.out.println("ОБЩИЙ ОТЧЕТ");

        for (Account account : accounts) {
            if (account instanceof DebitAccount) {
                debitAccCount ++;
                debitBalance += account.getBalance();
            }
            if (account instanceof CreditAccount) {
                creditAccCount++;
                creditBalance += account.getBalance();
            }

        }

        for (Transaction transaction : transactions) {
            if (transaction.getSuccess()) {
                successCount++;
            }
            else {
                failCount++;
            }
        }

        System.out.println("Дебетовых счетов всего: " + debitAccCount + ", суммарный баланс: " + debitBalance + " рублей");
        System.out.println("Кредитных счетов всего: " + creditAccCount + ", суммарный баланс: " + creditBalance + " рублей\n");

        System.out.println("Успешных операций всего: " + successCount);
        System.out.println("Неуспешных операций всего: " + failCount);
    }
}