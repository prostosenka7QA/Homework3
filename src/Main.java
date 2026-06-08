public class Main {

    public static void main(String[] args) {
        // 2. Масив з п'яти імен студентів
        String[] students = {"Максим", "Марія", "Арсеній", "Дмитро", "Микита"};

        System.out.println("--- Список студентів ---");
        for (int i = 0; i < students.length; i++) {
            System.out.println("Студент: " + students[i]);
        }

        // 3. Список (ArrayList) з містами
        java.util.ArrayList<String> cities = new java.util.ArrayList<>();
        cities.add("Київ");
        cities.add("Братислава");
        cities.add("Львів");
        cities.add("Одеса");

        System.out.println("\n--- Список міст ---");
        System.out.println(cities);

        // 4. Виклик методу ділення (тестуємо ділення на нуль)
        System.out.println("\n--- Тест ділення ---");
        divideNumbers(10, 2);

        // 5. Перевірка очікуваного і фактичного значення
        String expected = "Login successful";
        String actual = "Login successful";

        System.out.println("\n--- Результат автотесту ---");
        if (expected.equals(actual)) {
            System.out.println("Тест пройдено");
        } else {
            System.out.println("Тест не пройдено");
        }
    }

    // Метод для 4-го пункту
    public static void divideNumbers(int num1, int num2) {
        try {
            int result = num1 / num2;
            System.out.println("Результат ділення: " + result);
        } catch (ArithmeticException e) {
            System.out.println("На нуль ділити не можна");
        }
    }
}