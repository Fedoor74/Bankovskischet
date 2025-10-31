// BankAccountExample.java
import java.util.Random;

public class BankAccountExample {

    public static void main(String[] args) {
        Account account = new Account(0.0); // Инициализируем счет с нулевым балансом

        // Запускаем поток для пополнения счета
        Thread depositThread = new Thread(() -> {
            Random random = new Random();
            for (int i = 0; i < 10; i++) { // Пополняем несколько раз
                try {
                    Thread.sleep(250); // Небольшая задержка для демонстрации
                    double depositAmount = 10.0 + random.nextDouble() * 90.0; // Случайная сумма от 10 до 100
                    AccountService.deposit(account, depositAmount);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Поток пополнения прерван.");
                    break;
                }
            }
        });

        // Запускаем основной поток для ожидания и снятия
        Thread mainWithdrawalThread = new Thread(() -> {
            try {
                System.out.println("Пытаемся снять 100.0");
                AccountService.withdraw(account, 100.0); // Попробуем снять 100 единиц
                System.out.println("Остаток на балансе после снятия: " + account.getBalance());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Поток ожидания снятия прерван.");
            }
        });

        depositThread.start();
        mainWithdrawalThread.start();

        try {
            mainWithdrawalThread.join(); // Ждем завершения основного потока
            depositThread.join();        // Ждем завершения потока пополнения
        } catch (InterruptedException e) {
            System.out.println("Главный поток прерван.");
            Thread.currentThread().interrupt();
        }

        System.out.println("Финальный баланс: " + account.getBalance());
    }
}
//Создать класс Account для представления банковского аккаунта.
// Класс Account должен содержать поле balance для размещения
// баланса банковского счета, а также методы для пополнения баланса
// и снятия денег со счета.
//Организовать в отдельном потоке многократное пополнение баланса
// на произвольную сумму (может задаваться случайным образом).
//В классе Account реализовать метод, позволяющий ожидать пополнения
// баланса до требуемой суммы для снятия денег со счета.
//Главный класс должен:
//запускать поток для пополнения счета,
//вызывать метод, позволяющий снять деньги как только
//указанная сумма будет накоплена,
//выводить остаток на балансе.
//Обеспечить потокобезопасную работу приложения.