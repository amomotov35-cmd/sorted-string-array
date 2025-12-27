public class SortedStringArray {
    private String[] array;
    private int size;
    private int capacity;

    // Конструктор с начальной емкостью
    public SortedStringArray(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = initialCapacity;
        this.array = new String[capacity];
        this.size = 0;
    }

    // Конструктор по умолчанию
    public SortedStringArray() {
        this(10);
    }

    public void add(String element) {
        if (element == null) {
            throw new IllegalArgumentException("Element cannot be null");
        }

        // Увеличиваем массив при необходимости
        if (size == capacity) {
            resize();
        }

        // Находим позицию для вставки (<= для правильной сортировки)
        int insertIndex = 0;
        while (insertIndex < size && array[insertIndex].length() <= element.length()) {
            insertIndex++;
        }

        // Сдвигаем элементы вправо
        for (int i = size; i > insertIndex; i--) {
            array[i] = array[i - 1];
        }

        // Вставляем элемент
        array[insertIndex] = element;
        size++;
    }

    // Увеличение емкости массива
    private void resize() {
        capacity *= 2;
        String[] newArray = new String[capacity];
        System.arraycopy(array, 0, newArray, 0, size);
        array = newArray;
    }

    // Возвращает максимальный по длине элемент
    public String getMaxLengthElement() {
        if (size == 0) {
            throw new IllegalStateException("Array is empty");
        }
        return array[size - 1]; // Последний элемент самый длинный
    }

    // Возвращает среднюю длину элементов
    public double getAverageLength() {
        if (size == 0) {
            return 0.0;
        }

        int totalLength = 0;
        for (int i = 0; i < size; i++) {
            totalLength += array[i].length();
        }

        return (double) totalLength / size;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public String get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return array[index];
    }

    @Override
    public String toString() {
        if (size == 0) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(array[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}