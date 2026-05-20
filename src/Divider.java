//Создай класс Divider.
//Поля:
//int a
//int b
//Конструктор:
//принимает a и b
//Методы:
//divide() — возвращает результат деления a / b
//printResult() — выводит результат на экран
//Исключения:
//если b == 0, выбросить ArithmeticException с сообщением "На ноль делить нельзя"

public class Divider {
    private int a;
    private int b;

    public Divider(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public double divide() {
        if (b == 0) {
            throw new ArithmeticException("На ноль делить нельзя");
        }
        return (double) a / b;
    }

    // Метод printResult() — выводит результат на экран
    public void printResult() {
        try {
            double result = divide();
            System.out.println(a + " / " + b + " = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
