public class Module15_Tasks {

    public static void main(String[] args) {
// Задача 1: Объяви переменные всех 8 примитивных типов и выведи их значения

        byte byteValue = 100;
        short shortValue = 32767;
        int intValue = 2147483647;
        long longValue = 10000000000L;
        float floatValue = 3.14F;
        double doubleValue = 3.1415926;
        char charValue = 'F';
        boolean booleanValue = true;

        System.out.println("byte: " + byteValue);
        System.out.println("short: " + shortValue);
        System.out.println("int: " + intValue);
        System.out.println("long: " + longValue);
        System.out.println("float: " + floatValue);
        System.out.println("double: " + doubleValue);
        System.out.println("char: " + charValue);
        System.out.println("boolean: " + booleanValue);

// Задача 2:Создай константу для числа π и посчитай площадь круга
        final double PI = 3.1415926;
        double radius = 5.0;
        double area = PI * radius * radius;

        System.out.println("Площадь круга: " + area);
// Задача 2:Создай константу для числа π и посчитай площадь круга (с Math.pow)
        final double PI_2 = 3.1415926;
        double radius_2 = 5.0;
        double area_2 = PI_2 * Math.pow(radius, 2);

        System.out.println("Площадь круга: " + area_2);

// Задача 3: Подсчёт "стоимости" с использованием констант

        final double PRICE_PER_KG = 250.50;
        final double DISCOUNT = 0.10;
        final int MIN_KG_FOR_DISCOUNT = 10;

        double productKg = 12.0;
        double priceWithoutDiscount = productKg * PRICE_PER_KG;
        double finalPrice;

        if (productKg >= MIN_KG_FOR_DISCOUNT) {
            finalPrice = priceWithoutDiscount * (1 - DISCOUNT);
        } else {
            finalPrice = priceWithoutDiscount;
        }

        System.out.println("Стоимость без скидки: " + priceWithoutDiscount);
        System.out.println("Итоговая стоимость: " + finalPrice);
    }
}