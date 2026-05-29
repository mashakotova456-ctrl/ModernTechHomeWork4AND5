import java.util.*;

public class PhoneBook {
    private TreeMap<String, List<String>> contacts = new TreeMap<>();

    public void addContact(String name, String phone) {
        contacts.computeIfAbsent(name, k -> new ArrayList<>()).add(phone);
    }

    public List<String> findByName(String name) {
        return contacts.getOrDefault(name, Collections.emptyList());
    }

    public Map<String, List<String>> searchByName(String partialName) {
        Map<String, List<String>> result = new TreeMap<>();
        for (Map.Entry<String, List<String>> entry : contacts.entrySet()) {
            if (entry.getKey().toLowerCase().contains(partialName.toLowerCase())) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }

    public boolean removePhone(String name, String phone) {
        List<String> phones = contacts.get(name);
        if (phones == null) return false;
        boolean removed = phones.remove(phone);
        if (phones.isEmpty()) {
            contacts.remove(name);
        }
        return removed;
    }

    public List<String> findDuplicatePhones() {
        Map<String, String> phoneToName = new HashMap<>();
        Set<String> duplicates = new HashSet<>();
        for (Map.Entry<String, List<String>> entry : contacts.entrySet()) {
            for (String phone : entry.getValue()) {
                if (phoneToName.containsKey(phone)) {
                    duplicates.add(phone);
                } else {
                    phoneToName.put(phone, entry.getKey());
                }
            }
        }
        return new ArrayList<>(duplicates);
    }

    public void printStats() {
        int totalContacts = contacts.size();
        int totalPhones = 0;
        for (List<String> phones : contacts.values()) {
            totalPhones += phones.size();
        }
        double avg = totalContacts > 0 ? (double) totalPhones / totalContacts : 0;
        System.out.println("Всего контактов: " + totalContacts);
        System.out.println("Всего номеров: " + totalPhones);
        System.out.printf("Среднее номеров на контакт: %.2f%n", avg);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : contacts.entrySet()) {
            sb.append(entry.getKey()).append(": ").append(String.join(", ", entry.getValue())).append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        PhoneBook pb = new PhoneBook();
        pb.addContact("Анна Петрова", "+7-123-456-7890");
        pb.addContact("Борис Сидоров", "+7-987-654-3210");
        pb.addContact("Анна Каренина", "+7-555-123-4567");
        pb.addContact("Владимир Иванов", "+7-999-888-7766");
        pb.addContact("Дарья Смирнова", "+7-123-456-7890");

        System.out.println("=== Телефонная книга ===");
        System.out.println(pb);

        System.out.println("\n=== Поиск по 'анна' ===");
        Map<String, List<String>> found = pb.searchByName("анна");
        for (Map.Entry<String, List<String>> e : found.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }

        System.out.println("\n=== Дублирующиеся номера ===");
        List<String> dup = pb.findDuplicatePhones();
        System.out.println(dup);

        System.out.println("\n=== Статистика ===");
        pb.printStats();
    }
}
