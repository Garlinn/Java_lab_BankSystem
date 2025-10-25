import Base.Account;
import Base.Transaction;
import Processes.AccountProcesses;
import Processes.TransactionProcesses;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import Utils.Input;

public class Menu {
    private final Map<Integer, Account> accounts = new HashMap<>();
    private final TransactionProcesses transactionProcesses = new TransactionProcesses(accounts);
    private final AccountProcesses accountProcesses = new AccountProcesses(accounts, transactionProcesses);


    public void start() {
        while (true) {
            printMenu();
            int choice = Input.readInt("Выберите действие: ");
            switch (choice) {
                case 1 -> openAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> showBalance();
                case 5 -> accountProcesses.showTotalBalance();
                case 6 -> listAccountTransactions();
                case 7 -> listAllTransactions();
                case 8 -> searchTransactions();
                case 9 -> searchAccounts();
                case 0 -> {
                    System.out.println("Выход из программы...");
                    return;
                }
                default -> System.out.println("Неверный выбор, попробуйте снова.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== БАНК ===");
        System.out.println("1. Открыть счёт");
        System.out.println("2. Положить деньги");
        System.out.println("3. Снять деньги");
        System.out.println("4. Показать баланс");
        System.out.println("5. Показать общую сумму средств");
        System.out.println("6. Вывести транзакции одного счёта");
        System.out.println("7. Вывести все транзакции");
        System.out.println("8. Искать транзакцию по атрибутам");
        System.out.println("9. Искать счёт по атрибутам");
        System.out.println("0. Выход");
    }

    private void openAccount() {
        System.out.println("== Открытие счёта ==");
        String name = Input.readString("Введите название: ");
        Account acc = accountProcesses.createAccount(name);
        System.out.println("Счёт успешно создан: " + acc);
    }

    private void depositMoney() {
        System.out.println("== Пополнение счёта ==");
        int id = Input.readInt("Введите ID счёта: ");
        double amount = Input.readDouble("Введите сумму пополнения: ");
        accountProcesses.deposit(id, amount);
    }

    private void withdrawMoney() {
        System.out.println("== Снятие денег ==");
        int id = Input.readInt("Введите ID счёта: ");
        double amount = Input.readDouble("Введите сумму снятия: ");
        accountProcesses.withdraw(id, amount);
    }

    private void showBalance() {
        System.out.println("== Проверка баланса ==");
        int id = Input.readInt("Введите ID счёта: ");
        accountProcesses.showBalance(id);
    }

    private void listAccountTransactions() {
        System.out.println("== Транзакции одного счёта ==");
        int id = Input.readInt("Введите ID счёта: ");
        List<Transaction> transactions = transactionProcesses.listTransactions(id);
    }

    private void listAllTransactions() {
        List<Transaction> transactions = transactionProcesses.getAllTransactions();

        if (transactions.isEmpty()) {
            System.out.println("Транзакции отсутствуют.");
            return;
        }

        System.out.println("\nВсе транзакции:");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    private void searchTransactions() {
        System.out.println("== Поиск транзакций ==");
        System.out.println("1. По типу (DEPOSIT/WITHDRAW)");
        System.out.println("2. По диапазону суммы");
        System.out.println("3. По дате транзакции");
        System.out.println("4. По описанию");
        System.out.println("5. По нескольким атрибутам");

        int choice = Input.readInt("Выберите вариант поиска: ");
        List<Transaction> found = null;

        switch (choice) {
            case 1 -> {
                String type = Input.readString("Введите тип(deposit/withdraw): ");
                found = transactionProcesses.findByType(type);
            }
            case 2 -> {
                double min = Input.readDouble("Минимальная сумма: ");
                double max = Input.readDouble("Максимальная сумма: ");
                found = transactionProcesses.findByAmountRange(min, max);
            }
            case 3 -> {
                System.out.println("Введите начальную дату (YYYY-MM-DD): ");
                String start = Input.readString("> ");
                System.out.println("Введите конечную дату (YYYY-MM-DD): ");
                String end = Input.readString("> ");
                found = transactionProcesses.findByDateRange(start, end);
            }
            case 4 -> {
                String keyword = Input.readString("Введите ключевое слово: ");
                found = transactionProcesses.findByDescription(keyword);
            }
            case 5 -> transactionProcesses.searchByMultipleAttributes();

            default -> System.out.println("Неверный выбор.");
        }

        if (found == null || found.isEmpty()) {
            System.out.println("Транзакции не найдены.");
        } else {
            System.out.println("\nНайденные транзакции:");
            found.forEach(System.out::println);
        }
    }

    private void searchAccounts() {
        System.out.println("== Поиск счёта ==");
        String keyword = Input.readString("Введите название: ");
        List<Account> found = accountProcesses.searchAccounts(keyword);

        if (found.isEmpty()) {
            System.out.println("Совпадений не найдено.");
        } else {
            found.forEach(System.out::println);
        }
    }
}
