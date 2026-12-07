public class Module14_Tasks {
    public static void main(String[] args) {
        int number = 7;
        if (number % 2 == 0) {
            System.out.println("Чётное число");
        } else {
            System.out.println("Нечётное число");
        }
        int a = 15;
        int b = 23;

        if (a > b) {
            System.out.println("Максимальное число: " + a);
        } else {
            System.out.println("Максимальное число: " + b);
        }
        int signNumber = -5;

        if (signNumber > 0) {
            System.out.println("Знак числа: +");
        } else if (signNumber < 0) {
            System.out.println("Знак числа: -");
        } else {
            System.out.println("Знак числа: 0");
        }
        int year = 2024;

        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " — високосный год");
        } else {
            System.out.println(year + " — невисокосный год");
        }
    }
}