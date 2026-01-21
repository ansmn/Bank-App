//

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Bank bank = new Bank();

        while (true) {
            System.out.println("\nМ Е Н Ю");
            System.out.println("1. Создать клиента");
            System.out.println("2. Открыть дебетовый счёт");
            System.out.println("3. Открыть кредитный счёт");
            System.out.println("4. Пополнить");
            System.out.println("5. Снять");
            System.out.println("6. Перевести");
            System.out.println("7. Показать счета клиента");
            System.out.println("8. Показать транзакции");
            System.out.println("9. Отчёт банка");
            System.out.println("10. Выход");

            int button = scanner.nextInt();
            scanner.nextLine();

            switch (button) {
                case 1 -> {
                    // 1. Создать клиента
                    System.out.print("Введите ФИО клиента:");
                    String fullName = scanner.nextLine();
                    Customer customer = bank.createCustomer(fullName);
                    System.out.println("Клиент " + customer.getFullName() + " создан (ID: " + customer.getId()+")");
                }
                case 2 -> {
                    // 2. Открыть дебетовый счёт
                    System.out.print("Введите ID клиента: ");
                    int id = scanner.nextInt();
                    Customer owner = null;
                    for (Customer customer : bank.getCustomers()) {
                        if (id==customer.getId()) {
                            owner = customer;
                            break;
                        }
                    }
                    if (owner==null) {
                        System.out.println("Клиент не найден");
                        break;
                    }
                    Account debitAccount = bank.openDebitAccount(owner);
                    System.out.println("Открыт дебетовый счет № "+ debitAccount.getAccountNumber());
                }
                case 3 -> {
                    System.out.print("Введите ID клиента: ");
                    int id = scanner.nextInt();
                    Customer owner = null;
                    for (Customer customer : bank.getCustomers()) {
                        if (id==customer.getId()) {
                            owner = customer;
                            break;
                        }
                    }
                    if (owner==null) {
                        System.out.println("Клиент не найден");
                        break;
                    }
                    System.out.print("Введите лимит кредитного счета (руб.): ");
                    double creditLimit = scanner.nextDouble();
                    if (creditLimit < 0) {
                        System.out.println("Неккоректный лимит кридитного счета\nОшибка открытия счета");
                        break;
                    }
                    Account creditAccount = bank.openCreditAccount(owner, creditLimit);
                    System.out.println("Открыт кредитный счет № "+ creditAccount.getAccountNumber());
                }
                case 4 -> {
                    System.out.print("Введите номер счета: ");
                    String accountNumDeposit = scanner.nextLine();
                    System.out.print("Введите сумму для пополнения: ");
                    double amountDeposit = scanner.nextDouble();
                    System.out.println(bank.deposit(accountNumDeposit, amountDeposit) ? "Успешно": "Ошибка");
                }
                case 5 -> {
                    System.out.print("Введите номер счета: ");
                    String accountNumWithdraw = scanner.nextLine();
                    System.out.print("Введите сумму для снятия: ");
                    double amountWithdraw = scanner.nextDouble();
                    System.out.println(bank.withdraw(accountNumWithdraw, amountWithdraw) ? "Успешно": "Ошибка");
                }
                case 6 -> {
                    System.out.print("Введите номер счета отправителя: ");
                    String accountNumFrom = scanner.nextLine();
                    System.out.print("Введите номер счета получателя: ");
                    String accountNumTo = scanner.nextLine();
                    System.out.print("Введите сумму для перевода: ");
                    double amountTransfer = scanner.nextDouble();
                    System.out.println(bank.transfer(accountNumFrom, accountNumTo, amountTransfer) ? "Успешно": "Ошибка");
                }
                case 7 -> {
                    System.out.print("Введите ID клиента: ");
                    int customerId = scanner.nextInt();
                    bank.printCustomerAccounts(customerId);
                }
                case 8 -> {
                    bank.printTransactions();
                }
                case 9 -> {
                    bank.printReport();
                }
                case 10 -> {
                    return;
                }
                default -> System.out.println("Неправильный выбор");

            }
        }



    }
}