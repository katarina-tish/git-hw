import java.util.ArrayList;
import java.util.List;

public class Module24_Tasks {

    public static void main(String[] args) {
        List<String> shoppingList = new ArrayList<>();

        shoppingList.add("Молоко");
        shoppingList.add("Хлеб");
        shoppingList.add("Молоко");
        shoppingList.add("Молоко");
        shoppingList.add("Яйца");

        System.out.println("До удаления: " + shoppingList);

        removeAllOccurrences(shoppingList, "Молоко");

        System.out.println("После удаления: " + shoppingList);
    }

    public static void removeAllOccurrences(List<String> list, String item) {
        while (list.contains(item)) {
            list.remove(item);
        }
    }
}
