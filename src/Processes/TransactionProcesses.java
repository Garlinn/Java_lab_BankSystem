package Processes;

import Base.Account;
import Base.Transaction;
import java.util.*;
import java.util.stream.Collectors;
import Utils.Input;

public class TransactionProcesses {
    private final Map<Integer, Account> accounts;
    private final List<Transaction> allTransactions = new ArrayList<>();

    public TransactionProcesses(Map<Integer, Account> accounts) {
        this.accounts = accounts;
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(allTransactions);
    }

    public List<Transaction> listTransactions(int accountId) {
        Account acc = accounts.get(accountId);
        if (acc == null) {
            System.out.println("Счёт с ID " + accountId + " не найден.");
            return Collections.emptyList();
        }

        List<Transaction> tx = acc.getTransactions();
        if (tx.isEmpty()) {
            System.out.println("Для счёта №" + accountId + " транзакции отсутствуют.");
        } else {
            System.out.println("\nТранзакции счёта №" + accountId + ":");
            tx.forEach(System.out::println);
        }
        return tx;
    }

    public void addTransaction(Transaction transaction) {
        allTransactions.add(transaction);
    }

    public List<Transaction> findByType(String type) {
        return allTransactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    public List<Transaction> findByAmountRange(double min, double max) {
        return allTransactions.stream()
                .filter(t -> t.getAmount() >= min && t.getAmount() <= max)
                .collect(Collectors.toList());
    }

    public List<Transaction> findByDateRange(String startDate, String endDate) {
        return allTransactions.stream()
                .filter(t -> {
                    String dateOnly = t.getDate().toLocalDate().toString();
                    return (dateOnly.compareTo(startDate) >= 0 && dateOnly.compareTo(endDate) <= 0);
                })
                .collect(Collectors.toList());
    }

    public List<Transaction> findByDescription(String keyword) {
        return allTransactions.stream()
                .filter(t -> t.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

// комбинированный поиск

    public List<Transaction> findByAttributes(String type, Double minAmount, Double maxAmount, String startDate, String endDate, String keyword) {
        return allTransactions.stream().filter(t -> {
                    if (type != null && !t.getType().equalsIgnoreCase(type)) {
                        return false;
                    }
                    if (minAmount != null && t.getAmount() < minAmount) {
                        return false;
                    }
                    if (maxAmount != null && t.getAmount() > maxAmount) {
                        return false;
                    }
                    String dateOnly = t.getDate().toLocalDate().toString();
                    if (startDate != null && dateOnly.compareTo(startDate) < 0) {
                        return false;
                    }
                    if (endDate != null && dateOnly.compareTo(endDate) > 0) {
                        return false;
                    }
                    if (keyword != null && !t.getDescription().toLowerCase().contains(keyword.toLowerCase())) {
                        return false;
                    }

                    return true;
                }).collect(Collectors.toList());
    }

    public void searchByMultipleAttributes() {
        System.out.println("== Поиск по нескольким атрибутам ==");

        String type = Input.readString("Тип (DEPOSIT/WITHDRAW, Enter — пропустить): ");
        if (type.isBlank()) type = null;

        String minStr = Input.readString("Минимальная сумма (Enter — пропустить): ");
        Double min = minStr.isBlank() ? null : Double.parseDouble(minStr);

        String maxStr = Input.readString("Максимальная сумма (Enter — пропустить): ");
        Double max = maxStr.isBlank() ? null : Double.parseDouble(maxStr);

        String start = Input.readString("Начальная дата (YYYY-MM-DD, Enter — пропустить): ");
        if (start.isBlank()) start = null;

        String end = Input.readString("Конечная дата (YYYY-MM-DD, Enter — пропустить): ");
        if (end.isBlank()) end = null;

        String keyword = Input.readString("Ключевое слово в описании (Enter — пропустить): ");
        if (keyword.isBlank()) keyword = null;

        List<Transaction> found = findByAttributes(type, min, max, start, end, keyword);

        if (found.isEmpty()) {
            System.out.println("Транзакции не найдены.");
        } else {
            System.out.println("\nНайденные транзакции:");
            found.forEach(System.out::println);
        }
    }
}
