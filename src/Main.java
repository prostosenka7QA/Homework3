public class Main {

    public static void main(String[] args) {

        // Завдання 4: створюємо 2 об'єкти Product
        Product phone = new Product("Телефон", 15000.0, true);
        Product laptop = new Product("Ноутбук", 35000.0, true);

        phone.printProductInfo();
        laptop.printProductInfo();

        // Завдання 5: DiscountedProduct зі знижкою 10%
        DiscountedProduct tablet =
                new DiscountedProduct("Планшет", 20000.0, true, 10.0);

        double newPrice = tablet.calculateDiscountedPrice();
        System.out.println("Ціна Планшета зі знижкою: " + newPrice);

        // Завдання 7: перевіряємо хто є хто через спільний тип User
        User user1 = new Admin();
        User user2 = new Customer();

        if (user1 instanceof Admin) {
            System.out.println("user1 — це Admin. Роль: " + user1.getRole());
        }

        if (user2 instanceof Customer) {
            System.out.println("user2 — це Customer. Роль: " + user2.getRole());
        }
    }
}