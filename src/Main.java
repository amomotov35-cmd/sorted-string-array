public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testing SortedStringArray ===\n");

        // Тест 1: Создание и добавление элементов
        System.out.println("Test 1: Adding elements");
        SortedStringArray array = new SortedStringArray(3);

        array.add("apple");
        array.add("kiwi");
        array.add("banana");
        array.add("pear");
        array.add("strawberry");

        System.out.println("Array contents: " + array);
        System.out.println("Size: " + array.size());
        System.out.println("Elements in order:");
        for (int i = 0; i < array.size(); i++) {
            System.out.println("  [" + i + "]: \"" + array.get(i) + "\" (length: " + array.get(i).length() + ")");
        }

        // Тест 2: Максимальный элемент
        System.out.println("\nTest 2: Maximum length element");
        System.out.println("Max element: \"" + array.getMaxLengthElement() + "\"");

        // Тест 3: Средняя длина
        System.out.println("\nTest 3: Average length");
        System.out.printf("Average length: %.2f%n", array.getAverageLength());

        // Тест 4: Пустой массив
        System.out.println("\nTest 4: Empty array");
        SortedStringArray emptyArray = new SortedStringArray();
        System.out.println("Is empty: " + emptyArray.isEmpty());
        System.out.printf("Average length of empty: %.2f%n", emptyArray.getAverageLength());

        // Тест 5: Добавление строк одинаковой длины
        System.out.println("\nTest 5: Strings with same length");
        SortedStringArray sameLengthArray = new SortedStringArray();
        sameLengthArray.add("cat");
        sameLengthArray.add("dog");
        sameLengthArray.add("fox");
        System.out.println("Array: " + sameLengthArray);

        // Тест 6: Исключения
        System.out.println("\nTest 6: Exception handling");
        try {
            emptyArray.getMaxLengthElement();
        } catch (IllegalStateException e) {
            System.out.println("Expected exception for empty array: " + e.getMessage());
        }

        try {
            array.add(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Expected exception for null: " + e.getMessage());
        }

        System.out.println("\n=== All tests completed ===");
    }
}