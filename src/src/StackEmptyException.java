// Stack empty error
public class StackEmptyException extends Exception {

    public StackEmptyException() {
        super("Der Stack ist leer!");
    }

    public StackEmptyException(String message) {
        super(message);
    }
}