public class Calculator {

    // Метод приймає два цілих числа і повертає їх суму за допомогою return
    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        // Викликаємо метод add і записуємо результат у змінну
        int sumResult = add(12, 8);

        // Виводимо результат у консоль
        System.out.println("Результат додавання: " + sumResult);
    }
}
