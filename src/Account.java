// Account.java
public class Account {
    private double balance;

    public Account(double initialBalance) {
        this.balance = initialBalance;
    }

    // Синхронизированный геттер для баланса
    public synchronized double getBalance() {
        return balance;
    }

    // Синхронизированный сеттер для баланса
    protected synchronized void setBalance(double balance) {
        this.balance = balance;
    }
}

