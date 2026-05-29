import java.util.*;
import java.util.stream.*;

public class TextAnalyzer {

    public static Set<String> getUniqueWords(String text) {
        String[] words = text.toLowerCase().split("[\\s.,!?;:\"'()-]+");
        Set<String> unique = new TreeSet<>();
        for (String w : words) {
            if (!w.isEmpty()) unique.add(w);
        }
        return unique;
    }

    public static Set<String> commonWords(String text1, String text2) {
        Set<String> set1 = getUniqueWords(text1);
        Set<String> set2 = getUniqueWords(text2);
        Set<String> intersection = new TreeSet<>(set1);
        intersection.retainAll(set2);
        return intersection;
    }

    public static Set<String> uniqueToFirst(String text1, String text2) {
        Set<String> set1 = getUniqueWords(text1);
        Set<String> set2 = getUniqueWords(text2);
        Set<String> diff = new TreeSet<>(set1);
        diff.removeAll(set2);
        return diff;
    }

    public static Map<String, Integer> wordFrequency(String text) {
        String[] words = text.toLowerCase().split("[\\s.,!?;:\"'()-]+");
        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            if (!w.isEmpty()) {
                freq.put(w, freq.getOrDefault(w, 0) + 1);
            }
        }
        return freq;
    }

    public static List<Map.Entry<String, Integer>> topWords(String text, int n) {
        Map<String, Integer> freq = wordFrequency(text);
        return freq.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .limit(n)
            .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        String text1 = "Java — это язык программирования общего назначения. Java используется " +
            "для создания веб-приложений, мобильных приложений и корпоративных систем. " +
            "Java популярен благодаря своей кроссплатформенности и безопасности.";

        String text2 = "Python — это язык программирования высокого уровня. Python часто используется " +
            "для анализа данных, машинного обучения и автоматизации. Python популярен благодаря " +
            "своей простоте и читаемости кода.";

        System.out.println("=== Уникальные слова текста 1 ===");
        System.out.println(getUniqueWords(text1));

        System.out.println("\n=== Общие слова ===");
        System.out.println(commonWords(text1, text2));

        System.out.println("\n=== Слова только в тексте 1 ===");
        System.out.println(uniqueToFirst(text1, text2));

        System.out.println("\n=== Топ-5 частых слов текста 1 ===");
        List<Map.Entry<String, Integer>> top = topWords(text1, 5);
        for (Map.Entry<String, Integer> e : top) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }
    }
}
