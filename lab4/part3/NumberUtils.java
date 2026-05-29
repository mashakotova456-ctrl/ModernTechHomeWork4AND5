import java.util.List;

public class NumberUtils {

    public static double sum(List<? extends Number> numbers) {
        double sum = 0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }

    public static double average(List<? extends Number> numbers) {
        if (numbers.isEmpty()) {
            throw new IllegalArgumentException("Список пуст");
        }
        return sum(numbers) / numbers.size();
    }

    public static <T extends Comparable<T>> T findMax(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Список пуст или равен null");
        }
        T max = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).compareTo(max) > 0) {
                max = list.get(i);
            }
        }
        return max;
    }

    public static <T extends Comparable<T>> T findMin(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Список пуст или равен null");
        }
        T min = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).compareTo(min) < 0) {
                min = list.get(i);
            }
        }
        return min;
    }

    public static void fillWithIntegers(List<? super Integer> list, int n) {
        for (int i = 1; i <= n; i++) {
            list.add(i);
        }
    }

    public static void main(String[] args) {
        List<Integer> ints = List.of(1, 2, 3, 4, 5);
        System.out.println("Сумма [1,2,3,4,5]: " + sum(ints));

        List<Double> doubles = List.of(1.5, 2.5, 3.5);
        System.out.println("Сумма [1.5,2.5,3.5]: " + sum(doubles));

        System.out.println("Среднее [1,2,3,4,5]: " + average(ints));

        List<String> strings = List.of("яблоко", "апельсин", "банан");
        System.out.println("Максимум строк: " + findMax(strings));
        System.out.println("Минимум строк: " + findMin(strings));

        java.util.List<Number> numList = new java.util.ArrayList<>();
        fillWithIntegers(numList, 5);
        System.out.println("fillWithIntegers: " + numList);
    }
}
