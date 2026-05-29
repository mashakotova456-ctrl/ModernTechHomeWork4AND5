import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class WildcardDemo {

    public static void printAll(List<?> list) {
        System.out.print("Элементы: ");
        for (Object elem : list) {
            System.out.print(elem + " ");
        }
        System.out.println();
    }

    public static double sumNumbers(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    public static void addDefaults(List<? super String> list) {
        list.add("default1");
        list.add("default2");
    }

    public static void main(String[] args) {
        List<Integer> src = Arrays.asList(1, 2, 3);
        List<Number> dst = new ArrayList<>();
        dst.addAll(src);
        System.out.println("Копия из List<Integer> в List<Number>: " + dst);

        System.out.println("\n--- printAll ---");
        printAll(Arrays.asList("a", "b", "c"));
        printAll(Arrays.asList(1, 2, 3));

        System.out.println("\n--- sumNumbers ---");
        System.out.println("Сумма Integer: " + sumNumbers(Arrays.asList(1, 2, 3)));
        System.out.println("Сумма Double: " + sumNumbers(Arrays.asList(1.5, 2.5, 3.5)));

        System.out.println("\n--- addDefaults ---");
        List<Object> objList = new ArrayList<>();
        addDefaults(objList);
        System.out.println("После addDefaults: " + objList);
    }
}
