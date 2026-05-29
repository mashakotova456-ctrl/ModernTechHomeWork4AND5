import java.util.List;
import java.util.ArrayList;

public class EventSystem {
    public interface EventHandler<T> {
        void handle(T event);
    }

    public interface EventFilter<T> {
        boolean accept(T event);
    }

    public static class Event {
        private String type;
        private String data;
        private long timestamp;

        public Event(String type, String data) {
            this.type = type;
            this.data = data;
            this.timestamp = System.currentTimeMillis();
        }

        public String getType() { return type; }
        public String getData() { return data; }
        public long getTimestamp() { return timestamp; }

        @Override
        public String toString() {
            return "Event{type='" + type + "', data='" + data + "', timestamp=" + timestamp + "}";
        }
    }

    private List<EventHandler<Event>> handlers = new ArrayList<>();
    private EventFilter<Event> filter;

    public void setFilter(EventFilter<Event> filter) {
        this.filter = filter;
    }

    public void addHandler(EventHandler<Event> handler) {
        handlers.add(handler);
    }

    public void fire(Event event) {
        if (filter != null && !filter.accept(event)) {
            System.out.println("Событие отфильтровано: " + event);
            return;
        }
        for (EventHandler<Event> handler : handlers) {
            handler.handle(event);
        }
    }

    public static void main(String[] args) {
        EventSystem system = new EventSystem();

        system.setFilter(event -> "ERROR".equals(event.getType()));

        system.addHandler(event ->
            System.out.println("Обработано: " + event)
        );

        system.fire(new Event("INFO", "Система запущена"));
        system.fire(new Event("ERROR", "Ошибка соединения"));
        system.fire(new Event("DEBUG", "Отладочное сообщение"));
        system.fire(new Event("ERROR", "Критическая ошибка"));
    }
}
