// Stack full error
public class StackFullException extends Exception {

    public StackFullException() {
        super("Der Stack ist voll!");
    }

    public StackFullException(String message) {
        super(message);
    }
}