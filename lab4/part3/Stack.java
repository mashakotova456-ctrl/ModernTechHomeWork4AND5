import java.util.EmptyStackException;
import java.util.Arrays;

public class Stack<T> {
    private static final int INITIAL_CAPACITY = 10;
    private Object[] elements;
    private int size = 0;

    public Stack() {
        elements = new Object[INITIAL_CAPACITY];
    }

    public void push(T element) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        elements[size++] = element;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T element = (T) elements[--size];
        elements[size] = null;
        return element;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return (T) elements[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("=== Stack<String> ===");
        Stack<String> strStack = new Stack<>();
        strStack.push("Первый");
        strStack.push("Второй");
        strStack.push("Третий");
        System.out.println("peek: " + strStack.peek());
        System.out.println("pop: " + strStack.pop());
        System.out.println("pop: " + strStack.pop());
        System.out.println("Осталось: " + strStack);

        System.out.println("\n=== Stack<Integer> ===");
        Stack<Integer> intStack = new Stack<>();
        for (int i = 10; i <= 50; i += 10) {
            intStack.push(i);
        }
        System.out.println("Стек: " + intStack);
        while (!intStack.isEmpty()) {
            System.out.println("Извлечено: " + intStack.pop());
        }
    }
}
