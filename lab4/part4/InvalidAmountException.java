public class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(double amount) {
        super("Сумма должна быть положительной, получено: " + amount);
    }
}
