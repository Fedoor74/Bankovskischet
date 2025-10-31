
public class AccountService {

    public static void deposit(Account account, double amount) {
        if (amount > 0) {
            synchronized (account) {
                double currentBalance = account.getBalance();
                double newBalance = currentBalance + amount;
                account.setBalance(newBalance);
                System.out.println("Пополнение на: " + amount + ". Новый баланс: " + newBalance);
                // Уведомляем потоки, которые ждут изменения баланса
                account.notifyAll();
            }
        }
    }

    public static void withdraw(Account account, double amount) throws InterruptedException {
        synchronized (account) {
            while (account.getBalance() < amount) {
                System.out.println("Ожидание пополнения баланса до " + amount + " (текущий баланс: " + account.getBalance() + ")");
                // Ждем, пока баланс не станет достаточным
                account.wait();
            }
            double currentBalance = account.getBalance();
            double newBalance = currentBalance - amount;
            account.setBalance(newBalance);
            System.out.println("Снятие: " + amount + ". Новый баланс: " + newBalance);
        }
    }
}
