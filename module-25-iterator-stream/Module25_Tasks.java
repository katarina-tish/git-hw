import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class Module25_Tasks {

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        System.out.println("До удаления: " + numbers);
        removeEvenNumbers(numbers);
        System.out.println("После удаления: " + numbers);

        List<List<String>> words = List.of(
                List.of("кот", "слон", "а"),
                List.of("кот", "тигр", "собака"),
                List.of("а", "лиса")
        );

        List<String> result = flattenAndSort(words);
        System.out.println("Результат: " + result);
    }

    public static void removeEvenNumbers(List<Integer> numbers) {
        Iterator<Integer> iterator = numbers.iterator();

        while (iterator.hasNext()) {
            int number = iterator.next();

            if (number % 2 == 0) {
                iterator.remove();
            }
        }
    }

    public static List<String> flattenAndSort(List<List<String>> words) {
        return words.stream()
                .flatMap(List::stream)
                .distinct()
                .sorted(Comparator.comparingInt(String::length))
                .toList();
    }
}
