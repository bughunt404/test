import java.util.Scanner;

public class deistvie {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод чисел
        System.out.print("Введите первое число (a): ");
        int a = scanner.nextInt();
        System.out.print("Введите второе число (b): ");
        int b = scanner.nextInt();

        // Сравнение чисел
        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        // Выполнение операций
        int sum = a + b;
        int difference = a - b;
        int product = a * b;

        // Деление с защитой от деления на ноль
        if (b != 0) {
            double division = (double) a / b;
            System.out.println("Результат деления a / b = " + division);
        } else {
            System.out.println("Деление невозможно, b равно 0");
        }

        System.out.println("Сумма a + b = " + sum);
        System.out.println("Разность a - b = " + difference);
        System.out.println("Произведение a * b = " + product);
    }
}