public class Main {

    public static void main(String[] args) {
        // 1. Вивід Hello, World!
        System.out.println("Hello, World!");

        // 2. Змінні базових типів та їх вивід
        String textVariable = "Тест";
        int integerVariable = 20;
        double decimalVariable = 15.5;
        boolean booleanVariable = true;

        System.out.println("String: " + textVariable);
        System.out.println("int: " + integerVariable);
        System.out.println("double: " + decimalVariable);
        System.out.println("boolean: " + booleanVariable);

        // 3. Перевірка віку (if-else)
        int age = 17;
        if (age < 18) {
            System.out.println("Доступ заборонено");
        } else {
            System.out.println("Доступ дозволено");
        }

        // 4. Перевірка дня тижня (switch-case)
        String dayOfWeek = "Saturday";
        switch (dayOfWeek) {
            case "Monday":
            case "Tuesday":
            case "Wednesday":
            case "Thursday":
            case "Friday":
                System.out.println("Робочий день");
                break;
            case "Saturday":
            case "Sunday":
                System.out.println("Вихідний день");
                break;
            default:
                System.out.println("Некоректний день");
        }

        // 5. Цикл for від 1 до 5
        for (int i = 1; i <= 5; i = i + 1) {
            System.out.println("Число: " + i);
        }

        // 6. Виклик лінійного пошуку
        int[] numbers = {10, 25, 43, 87, 50};
        int elementToFind = 87;
        int resultIndex = linearSearch(numbers, elementToFind);
        System.out.println("Індекс знайденого елемента: " + resultIndex);
    }

    // Метод лінійного пошуку
    public static int linearSearch(int[] array, int element) {
        for (int i = 0; i < array.length; i = i + 1) {
            if (array[i] == element) {
                return i;
            }
        }
        return -1;
    }
}