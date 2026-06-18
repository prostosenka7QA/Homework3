import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

public class Main {

    // Метод ділення з обробкою ділення на нуль
    public static double divide(double a, double b) {
        try {
            if (b == 0) {
                throw new ArithmeticException("Не можна ділити на нуль!");
            }
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Помилка: " + e.getMessage());
            return 0;
        } finally {
            // finally виконується ЗАВЖДИ — і при помилці, і без неї
            System.out.println("Операція завершена");
        }
    }

    // Метод перевірки ціни — кидає наш власний виняток
    public static void validatePrice(double price)
            throws InvalidPriceException {
        if (price <= 0) {
            throw new InvalidPriceException(
                    "Ціна не може бути 0 або від'ємною! Ти ввів: " + price);
        }
    }

    public static void main(String[] args) {

        // Завдання 1: ArrayList
        ArrayList<Product> список = new ArrayList<>();
        список.add(new Product("Телефон", 15000.0, true));
        список.add(new Product("Ноутбук", 35000.0, true));
        список.add(new Product("Навушники", 3000.0, false));

        System.out.println("=== Всі продукти ===");
        for (Product p : список) {
            p.printProductInfo();
        }

        // Завдання 2: HashSet
        HashSet<String> категорії = new HashSet<>();
        категорії.add("Електроніка");
        категорії.add("Одяг");
        категорії.add("Побутова техніка");
        категорії.add("Електроніка"); // дублікат — не додасться

        System.out.println("Кількість категорій: " + категорії.size());
        System.out.println("Є Електроніка? " + категорії.contains("Електроніка"));
        System.out.println("Є Іграшки? " + категорії.contains("Іграшки"));

        // Завдання 3: HashMap
        HashMap<String, Double> ціни = new HashMap<>();
        ціни.put("Телефон", 15000.0);
        ціни.put("Ноутбук", 35000.0);
        ціни.put("Навушники", 3000.0);

        System.out.println("\n=== Всі ціни ===");
        for (String назва : ціни.keySet()) {
            System.out.println(назва + " коштує " + ціни.get(назва));
        }

        // Завдання 4: ділення
        System.out.println("\n=== Ділення ===");
        double результат1 = divide(10, 2);
        System.out.println("10 / 2 = " + результат1);

        double результат2 = divide(10, 0);
        System.out.println("10 / 0 = " + результат2);

        // Завдання 5: перевірка ціни
        System.out.println("\n=== Перевірка ціни ===");
        try {
            validatePrice(500.0);
            System.out.println("Ціна 500 — все гаразд");

            validatePrice(-5.0);
            System.out.println("Цей рядок не виконається");
        } catch (InvalidPriceException e) {
            System.out.println("Спіймали виняток: " + e.getMessage());
        }
    }
}