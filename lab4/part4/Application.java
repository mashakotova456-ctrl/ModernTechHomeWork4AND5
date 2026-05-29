public class Application {
    public static void main(String[] args) {
        DataService service = new DataService();

        try {
            System.out.println(service.getData(1));
        } catch (ServiceException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            System.out.println(service.getData(-1));
        } catch (ServiceException e) {
            System.out.println("Ошибка сервиса: " + e.getMessage());
            System.out.println("Причина: " + e.getCause().getMessage());
            System.out.println("\nПолный стек:");
            e.printStackTrace();
        }
    }
}
