public class Product {
    private String name;
    private double price;
    private boolean available;

    // Конструктор
    public Product(String name, double price, boolean available) {
        this.name = name;
        this.price = price;
        this.available = available;
    }

    // Гетери
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public boolean isAvailable() {
        return available;
    }

    // Сетери
    public void setName(String name) {
        this.name = name;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Виведення інформації
    public void printProductInfo() {
        System.out.println("Назва: " + name);
        System.out.println("Ціна: " + price);
        System.out.println("Доступний: " + available);
    }
}