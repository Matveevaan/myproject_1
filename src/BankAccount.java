//Создай класс BankAccount.
//Поля:
//String owner
//double balance
//Конструктор:
//принимает имя владельца и начальный баланс
//если начальный баланс меньше 0, выбрасывает IllegalArgumentException
//Методы:
//deposit(double amount) — пополнение счёта
//withdraw(double amount) — снятие денег
//getBalance() — вернуть баланс
//printInfo() — вывести информацию о счёте
//Исключения:
//если amount <= 0, выбрасывать исключение
public class BankAccount {
    private String owner;
    private double balance;

    // Конструктор: принимает имя владельца и начальный баланс
    public BankAccount(String owner, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.owner = owner;
        this.balance = balance;
    }


    // Метод deposit — пополнение счёта
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть положительной");
        }
        balance += amount;
        System.out.println("Счёт пополнен на " + amount + ". Текущий баланс: " + balance);
    }

    // Метод withdraw — снятие денег
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть положительной");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Недостаточно средств на счету");
        }
        balance -= amount;
        System.out.println("Снято " + amount + ". Текущий баланс: " + balance);
    }

    // Метод getBalance — вернуть баланс
    public double getBalance() {
        return balance;

    }

    // Метод printInfo — вывести информацию о счёте
    public void printInfo() {
        System.out.println("Владелец: " + owner + ", Баланс: " + balance);
    }
}
