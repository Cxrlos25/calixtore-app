package pe.com.calixtore.exception;

public class StockInsufficientException extends BusinessRuleException {

    public StockInsufficientException(String message) {
        super(message);
    }
}
