import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Module23_Tasks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Введите первое целое число:");
            int a = scanner.nextInt();

            System.out.println("Введите операцию (+, -, *, /):");
            String operation = scanner.next();

            System.out.println("Введите второе целое число:");
            int b = scanner.nextInt();

            long result;

            switch (operation) {
                case "+":
                    result = (long) a + b;
                    break;
                case "-":
                    result = (long) a - b;
                    break;
                case "*":
                    result = (long) a * b;
                    break;
                case "/":
                    if (b == 0) {
                        throw new ArithmeticException("Деление на ноль");
                    }
                    result = (long) a / b;
                    break;
                default:
                    System.out.println("Ошибка: неизвестная операция");
                    return;
            }

            if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
                throw new ArithmeticException("Переполнение");
            }

            System.out.println("Результат: " + result);
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: введите целое число в диапазоне int");
        } catch (NoSuchElementException e) {
            System.out.println("Ошибка: не хватает данных");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
