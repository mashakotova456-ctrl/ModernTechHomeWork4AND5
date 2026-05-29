import java.io.*;
import java.util.*;

public class FileOperations {

    public static void writeLines(String filename, List<String> lines) throws IOException {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(filename)))) {
            for (String line : lines) {
                pw.println(line);
            }
        }
    }

    public static List<String> readLines(String filename) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }

    public static void printFileStats(String filename) throws IOException {
        List<String> lines = readLines(filename);
        int lineCount = lines.size();
        int wordCount = 0;
        int charCount = 0;
        for (String line : lines) {
            wordCount += line.isEmpty() ? 0 : line.split("\\s+").length;
            charCount += line.length();
        }
        System.out.println("Строк: " + lineCount + ", Слов: " + wordCount + ", Символов: " + charCount);
    }

    public static List<String> grep(String filename, String keyword) throws IOException {
        List<String> matches = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.contains(keyword)) {
                    matches.add(line);
                }
            }
        }
        return matches;
    }

    public static void copyFile(String source, String destination) throws IOException {
        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(destination)) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        List<String> lines = Arrays.asList(
            "Java — это язык программирования общего назначения.",
            "Он используется для создания веб-приложений.",
            "Java обеспечивает высокую производительность.",
            "Многие компании используют Java для своих проектов.",
            "Изучение Java открывает много возможностей."
        );

        String filename = "test_output.txt";
        writeLines(filename, lines);
        System.out.println("=== Записано в файл ===");
        lines.forEach(System.out::println);

        System.out.println("\n=== Прочитано из файла ===");
        List<String> readBack = readLines(filename);
        readBack.forEach(System.out::println);

        System.out.println("\n=== Статистика ===");
        printFileStats(filename);

        System.out.println("\n=== Поиск 'Java' ===");
        List<String> matches = grep(filename, "Java");
        matches.forEach(System.out::println);

        String copyName = "test_output_copy.txt";
        copyFile(filename, copyName);
        System.out.println("\n=== Копия создана: " + copyName + " ===");
        System.out.println("Содержимое копии:");
        readLines(copyName).forEach(System.out::println);

        new File(filename).delete();
        new File(copyName).delete();
    }
}
