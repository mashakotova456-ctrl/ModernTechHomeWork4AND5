import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class FileSearchTask implements Callable<List<String>> {
    private String filename;
    private String keyword;

    public FileSearchTask(String filename, String keyword) {
        this.filename = filename;
        this.keyword = keyword;
    }

    @Override
    public List<String> call() {
        List<String> results = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) {
            results.add(filename + ": файл не найден");
            return results;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNum = 0;
            while ((line = br.readLine()) != null) {
                lineNum++;
                if (line.toLowerCase().contains(keyword.toLowerCase())) {
                    results.add(filename + ":" + lineNum + ": " + line);
                }
            }
        } catch (IOException e) {
            results.add(filename + ": ошибка чтения: " + e.getMessage());
        }
        return results;
    }

    public static void searchInFiles(List<String> files, String keyword)
            throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        List<Future<List<String>>> futures = new ArrayList<>();

        for (String file : files) {
            FileSearchTask task = new FileSearchTask(file, keyword);
            futures.add(executor.submit(task));
        }

        for (Future<List<String>> future : futures) {
            List<String> results = future.get();
            for (String line : results) {
                System.out.println(line);
            }
        }

        executor.shutdown();
    }

    public static void main(String[] args) throws Exception {
        String[] fileContents = {
            "Java — это язык программирования.\nJava поддерживает ООП.\nМногие серверы используют Java.",
            "Python — это динамический язык.\nPython прост в изучении.\nJava и Python — оба популярны.",
            "JavaScript используется в браузерах.\nJava используется на серверах.\nОба языка популярны."
        };

        List<String> filenames = new ArrayList<>();
        for (int i = 0; i < fileContents.length; i++) {
            String name = "file" + (i + 1) + ".txt";
            try (PrintWriter pw = new PrintWriter(name)) {
                pw.print(fileContents[i]);
            }
            filenames.add(name);
        }

        System.out.println("=== Поиск 'java' в файлах ===");
        searchInFiles(filenames, "java");

        for (String name : filenames) {
            new File(name).delete();
        }
    }
}
