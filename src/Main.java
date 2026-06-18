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
        ArrayList<Product> list = new ArrayList<>();
        list.add(new Product("Телефон", 15000.0, true));
        list.add(new Product("Ноутбук", 35000.0, true));
        list.add(new Product("Навушники", 3000.0, false));

        System.out.println("=== Всі продукти ===");
        for (Product p : list) {
            p.printProductInfo();
        }

        // Завдання 2: HashSet
        HashSet<String> kategoty = new HashSet<>();
        kategoty.add("Електроніка");
        kategoty.add("Одяг");
        kategoty.add("Побутова техніка");
        kategoty.add("Електроніка"); // дублікат — не додасться

        System.out.println("Кількість категорій: " + kategoty.size());
        System.out.println("Є Електроніка? " + kategoty.contains("Електроніка"));
        System.out.println("Є Іграшки? " + kategoty.contains("Іграшки"));

        // Завдання 3: HashMap
        HashMap<String, Double> price = new HashMap<>();
        price.put("Телефон", 15000.0);
        price.put("Ноутбук", 35000.0);
        price.put("Навушники", 3000.0);

        System.out.println("\n=== Всі ціни ===");
        for (String name : price.keySet()) {
            System.out.println(name + " коштує " + price.get(name));
        }

        // Завдання 4: ділення
        System.out.println("\n=== Ділення ===");
        double rezult1 = divide(10, 2);
        System.out.println("10 / 2 = " + rezult1);

        double rezult2 = divide(10, 0);
        System.out.println("10 / 0 = " + rezult2);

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