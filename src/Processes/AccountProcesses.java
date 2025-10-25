package Processes;

import Base.Account;
import Base.Transaction;
import java.util.*;

public class AccountProcesses {
    private final Map<Integer, Account> accounts;
    private final TransactionProcesses transactionProcesses;
    private static int nextId = 1;

    public AccountProcesses(Map<Integer, Account> accounts, TransactionProcesses transactionProcesses) {
        this.accounts = accounts;
        this.transactionProcesses = transactionProcesses;
    }

    public Account createAccount(String Name) {
        Account account = new Account(nextId++, Name);
        accounts.put(account.getAccountId(), account);
        System.out.println("Создан счёт №" + account.getAccountId() + " для " + Name);
        return account;
    }

    public Account findAccountById(int id) {
        return accounts.get(id);
    }

    public void deposit(int id, double amount) {
        Account acc = findAccountById(id);
        if (acc == null) {
            System.out.println("Счёт с ID " + id + " не найден.");
            return;
        }

        Transaction transaction = acc.deposit(amount);
        if (transaction != null) {
            transactionProcesses.addTransaction(transaction);
        }
    }

    public void withdraw(int id, double amount) {
        Account acc = findAccountById(id);
        if (acc == null) {
            System.out.println("Счёт с ID " + id + " не найден.");
            return;
        }

        Transaction transaction = acc.withdraw(amount);
        if (transaction != null) {
            transactionProcesses.addTransaction(transaction);
        }
    }

    public void showBalance(int id) {
        Account acc = findAccountById(id);
        if (acc == null) {
            System.out.println("Счёт с ID " + id + " не найден.");
            return;
        }
        acc.showBalance();
    }

    public double getTotalBalance() {
        return accounts.values().stream().mapToDouble(Account::getBalance).sum();
    }
    public void showTotalBalance() {
        double total = getTotalBalance();
        System.out.printf("Общая сумма средств на всех счетах: %.2f у.е.%n", total);
    }

    public List<Account> searchAccounts(String keyword) {
        List<Account> results = new ArrayList<>();
        for (Account acc : accounts.values()) {
            if (acc.getName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(acc);
            }
        }

        if (results.isEmpty()) {
            System.out.println("Счета с именем, содержащим \"" + keyword + "\", не найдены.");
        }

        return results;
    }
}
