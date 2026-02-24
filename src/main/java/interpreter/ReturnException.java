package interpreter;

/**
 * Thrown when a RETURN (function result assignment + end of function) is encountered.
 * This is how we unwind the call stack and carry the return value back to the caller.
 */
public class ReturnException extends RuntimeException {
    private final Object value;

    public ReturnException(Object value) {
        super(null, null, true, false);  // lightweight, no stack trace needed
        this.value = value;
    }

    public Object getValue() {
        return value;
    }
}
