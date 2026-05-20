import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("==== Задача 1 ==== \n");
        Divider divider1 = new Divider(10, 2);
        divider1.printResult();

        Divider divider2 = new Divider(10, 0);
        divider2.printResult();

        System.out.println("\n==== Задача 2 ==== \n");
        try {
            BankAccount account = new BankAccount("Иван", 1000);
            account.printInfo();
            account.deposit(500);
            account.withdraw(200);
            System.out.println("Баланс: " + account.getBalance());

            BankAccount badAccount = new BankAccount("Пётр", -100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания счёта: " + e.getMessage());
        }

        System.out.println("\n==== Задача 3 ==== \n");

        System.out.println("Попытка создать пользователя 1:");
        try {
            User user1 = new User("ivan123", "ivan@mail.ru", 25);
            System.out.print("УСПЕХ: ");
            user1.printUserInfo();
        } catch (InvalidLoginException e) {
            System.out.println("ОШИБКА ЛОГИНА: " + e.getMessage());
        } catch (InvalidEmailException e) {
            System.out.println("ОШИБКА EMAIL: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("ОШИБКА ВОЗРАСТА: " + e.getMessage());
        }

        System.out.println("\nПопытка создать пользователя 2:");
        try {
            User user2 = new User("pet", "petr@mail.ru", 30);
            System.out.print("УСПЕХ: ");
            user2.printUserInfo();
        } catch (InvalidLoginException e) {
            System.out.println("ОШИБКА ЛОГИНА: " + e.getMessage());
        } catch (InvalidEmailException e) {
            System.out.println("ОШИБКА EMAIL: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("ОШИБКА ВОЗРАСТА: " + e.getMessage());
        }

        System.out.println("\nПопытка создать пользователя 3:");
        try {
            User user3 = new User("olga78", "olgamail.ru", 20);
            System.out.print("УСПЕХ: ");
            user3.printUserInfo();
        }catch (InvalidLoginException e) {
            System.out.println("ОШИБКА ЛОГИНА: " + e.getMessage());
        } catch (InvalidEmailException e) {
            System.out.println("ОШИБКА EMAIL: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("ОШИБКА ВОЗРАСТА: " + e.getMessage());
        }
    }

}