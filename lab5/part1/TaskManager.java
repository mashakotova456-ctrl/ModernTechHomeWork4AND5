import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class TaskManager {
    private List<String> tasks = new ArrayList<>();

    public void addTask(String task) {
        tasks.add(task);
    }

    public void addTaskAtPosition(String task, int position) {
        if (position >= 0 && position <= tasks.size()) {
            tasks.add(position, task);
        } else {
            tasks.add(task);
        }
    }

    public boolean removeTask(String task) {
        return tasks.remove(task);
    }

    public String getTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            return tasks.get(index);
        }
        return null;
    }

    public List<String> searchTasks(String keyword) {
        List<String> result = new ArrayList<>();
        for (String task : tasks) {
            if (task.toLowerCase().contains(keyword.toLowerCase())) {
                result.add(task);
            }
        }
        return result;
    }

    public void sortTasks() {
        Collections.sort(tasks);
    }

    public void printAll() {
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public static void main(String[] args) {
        TaskManager tm = new TaskManager();
        tm.addTask("Написать отчёт");
        tm.addTask("Провести тестирование");
        tm.addTask("Сдать проект");
        tm.addTask("Подготовить презентацию");

        System.out.println("=== Все задачи ===");
        tm.printAll();

        tm.addTaskAtPosition("Срочно: исправить критический баг", 0);
        System.out.println("\n=== После вставки в начало ===");
        tm.printAll();

        System.out.println("\n=== Поиск по ключевому слову 'тест' ===");
        List<String> found = tm.searchTasks("тест");
        for (String t : found) {
            System.out.println("- " + t);
        }

        tm.sortTasks();
        System.out.println("\n=== После сортировки ===");
        tm.printAll();
    }
}
