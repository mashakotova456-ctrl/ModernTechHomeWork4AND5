import java.util.function.Function;

public class Result<T> {
    private final T value;
    private final Exception error;
    private final boolean success;

    private Result(T value, Exception error, boolean success) {
        this.value = value;
        this.error = error;
        this.success = success;
    }

    public static <T> Result<T> success(T value) {
        return new Result<>(value, null, true);
    }

    public static <T> Result<T> failure(Exception error) {
        return new Result<>(null, error, false);
    }

    public boolean isSuccess() {
        return success;
    }

    public T getValue() {
        return value;
    }

    public Exception getError() {
        return error;
    }

    public T getOrDefault(T defaultValue) {
        return success ? value : defaultValue;
    }

    public <R> Result<R> map(Function<T, R> mapper) {
        if (success) {
            try {
                return Result.success(mapper.apply(value));
            } catch (Exception e) {
                return Result.failure(e);
            }
        } else {
            return Result.failure(error);
        }
    }

    @Override
    public String toString() {
        if (success) {
            return "Result{success=true, value=" + value + "}";
        } else {
            return "Result{success=false, error=" + error.getMessage() + "}";
        }
    }

    public static Result<Integer> divide(int a, int b) {
        try {
            return Result.success(a / b);
        } catch (ArithmeticException e) {
            return Result.failure(e);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== divide(10, 2) ===");
        Result<Integer> r1 = divide(10, 2);
        System.out.println(r1);

        System.out.println("\n=== divide(10, 0) ===");
        Result<Integer> r2 = divide(10, 0);
        System.out.println(r2);

        System.out.println("\n=== getOrDefault ===");
        System.out.println("Успех: " + r1.getOrDefault(-1));
        System.out.println("Ошибка: " + r2.getOrDefault(-1));

        System.out.println("\n=== Цепочка map ===");
        Result<Integer> mapped = divide(10, 2)
            .map(x -> x * 2)
            .map(x -> x + 5);
        System.out.println("(10/2)*2+5 = " + mapped.getValue());
    }
}
