//Создай класс User.
//Поля:
//String login
//String email
//int age
//Конструктор:
//принимает все 3 поля
//внутри конструктора вызывает методы-проверки
//Методы:
//validateLogin(String login)
//validateEmail(String email)
//validateAge(int age)
//printUserInfo()
//Правила проверки:
//login не должен быть null и должен содержать минимум 4 символа
//email должен содержать @
//age должен быть не меньше 12
//Исключения:
//при неправильном логине выбрасывать InvalidLoginException
//при неправильном email выбрасывать InvalidEmailException
//при неправильном возрасте выбрасывать InvalidAgeException
//Все 3 исключения сделать своими классами.
//В main():
//попробовать создать несколько пользователей
//обработать исключения через try-catch
//вывести, какой пользователь создан успешно, а где произошла ошибка

public class User {
    private String login;
    private String email;
    private int age;

    public User(String login, String email, int age) throws InvalidLoginException,
            InvalidEmailException, InvalidAgeException {

        validateLogin(login);
        validateEmail(email);
        validateAge(age);

        this.login = login;
        this.email = email;
        this.age = age;
    }

    private void validateLogin(String login) throws InvalidLoginException {
        if (login == null || login.length() < 4) {
            throw new InvalidLoginException("Логин должен быть не null и содержать минимум 4 символа. Введён: " + login);
        }
    }
    private void validateEmail(String email) throws InvalidEmailException {
        if (email == null || !email.contains("@")) {
            throw new InvalidEmailException("Email должен содержать символ '@'. Введён: " + email);
        }
    }
    private void validateAge(int age) throws InvalidAgeException {
        if (age < 12) {
            throw new InvalidAgeException("Возраст должен быть не меньше 12 лет. Введён: " + age);
        }
    }
    public void printUserInfo() {
        System.out.println("Пользователь: логин=" + login + ", email=" + email + ", возраст=" + age);
    }

}
