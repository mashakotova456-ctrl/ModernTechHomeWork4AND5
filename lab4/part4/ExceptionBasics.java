public class ExceptionBasics {
    public static void main(String[] args) {
        System.out.println("=== 1. Деление ===");
        int[] divisors = {2, 0, 5, 0, 1};
        for (int d : divisors) {
            try {
                int result = 100 / d;
                System.out.println("100 / " + d + " = " + result);
            } catch (ArithmeticException e) {
                System.out.println("Ошибка: деление на " + d + " — " + e.getMessage());
            }
        }

        System.out.println("\n=== 2. Массив ===");
        int[] arr = {10, 20, 30};
        int[] indices = {0, 1, 5, 2, -1};
        for (int i : indices) {
            try {
                System.out.println("arr[" + i + "] = " + arr[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Ошибка: индекс " + i + " вне диапазона — " + e.getMessage());
            }
        }

        System.out.println("\n=== 3. Парсинг ===");
        String[] strs = {"42", "abc", "100", "3.14", "-7"};
        for (String s : strs) {
            try {
                int val = Integer.parseInt(s);
                System.out.println("Парсинг '" + s + "' = " + val);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: '" + s + "' не является целым числом — " + e.getMessage());
            }
        }
    }
}
