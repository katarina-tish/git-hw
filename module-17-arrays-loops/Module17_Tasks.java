import java.util.Arrays;
import java.util.Random;

public class Module17_Tasks {

    public static void main(String[] args) {

        // Задача 1: Найти первое число от 10, которое делится на 7, пропуская чётные.
        int number = 10;

        while (true) {
            if (number % 2 == 0) {
                number++;
                continue;
            }

            if (number % 7 == 0) {
                System.out.println("Первое подходящее число: " + number);
                break;
            }

            number++;
        }
        // Задача 2: Заполняет массив из 10 случайных чисел от 1 до 100.
        //Выводит массив.
        // Находит сумму, среднее, максимум, минимум.
        //Считает количество чётных и нечётных.
        //Разворачивает массив и выводит его.
        //Сортирует и выводит отсортированный массив.
        int[] numbers = new int[10];
        Random random = new Random();

// Заполнение массива случайными числами от 1 до 100
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100) + 1;
        }

        System.out.println("Исходный массив: " + Arrays.toString(numbers));

        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];
        int evenCount = 0;
        int oddCount = 0;

// Поиск суммы, максимума, минимума и количества чётных/нечётных
        for (int currentNumber : numbers) {
            sum += currentNumber;

            if (currentNumber > max) {
                max = currentNumber;
            }

            if (currentNumber < min) {
                min = currentNumber;
            }

            if (currentNumber % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        double average = (double) sum / numbers.length;

        System.out.println("Сумма: " + sum);
        System.out.println("Среднее: " + average);
        System.out.println("Максимум: " + max);
        System.out.println("Минимум: " + min);
        System.out.println("Чётных чисел: " + evenCount);
        System.out.println("Нечётных чисел: " + oddCount);

// Разворот массива
        for (int left = 0; left < numbers.length / 2; left++) {
            int right = numbers.length - 1 - left;
            int temporary = numbers[left];

            numbers[left] = numbers[right];
            numbers[right] = temporary;
        }

        System.out.println("Развёрнутый массив: " + Arrays.toString(numbers));

// Сортировка массива по возрастанию
        Arrays.sort(numbers);

        System.out.println("Отсортированный массив: " + Arrays.toString(numbers));
    }
}