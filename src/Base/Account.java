package Base;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private final int accountId;
    private final String Name;
    private double balance;
    private final List<Transaction> transactions;

    public Account(int accountId, String Name) {
        this.accountId = accountId;
        this.Name = Name;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public int getAccountId() {
        return accountId;
    }

    public String getName() {
        return Name;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public Transaction deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Сумма должна быть положительной.");
            return null;
        }
        balance += amount;
        Transaction transaction = new Transaction("DEPOSIT", amount, "Пополнение счёта");
        transactions.add(transaction);
        System.out.println("На счёт зачислено " + amount + " у.е. Текущий баланс: " + balance);
        return transaction;
    }

    public Transaction withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Сумма должна быть положительной.");
            return null;
        }
        if (amount > balance) {
            System.out.println("Недостаточно средств. Баланс: " + balance + " у.е.");
            return null;
        }
        balance -= amount;
        Transaction transaction = new Transaction("WITHDRAW", amount, "Снятие со счёта");
        transactions.add(transaction);
        System.out.println("Со счёта снято " + amount + " у.е. Текущий баланс: " + balance + " у.е.");
        return transaction;
    }

    public void showBalance() {
        System.out.println("Баланс счёта №" + accountId + " (" + Name + "): " + balance + " у.е.");
    }

    @Override
    public String toString() {
        return "Счёт №" + accountId + " | Название: " + Name + " | Баланс: " + balance + " у.е.";
    }
}
