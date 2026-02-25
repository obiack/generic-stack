// Generic stack implementation (LIFO)
public class Stack<T> {

    private Object[] elements;
    private int stackSize = 0;
    private int top = 0;

    // Default size = 10
    public Stack() {
        this(10);
    }

    public Stack(int stackSize) {
        this.stackSize = stackSize;
        this.elements = new Object[stackSize];
    }

    // Add element to stack
    public void push(T element) throws StackFullException {
        if (top >= stackSize) {
            throw new StackFullException();
        }
        elements[top++] = element;
    }

    // Remove and return top element
    public T pop() throws StackEmptyException {
        if (top == 0) {
            throw new StackEmptyException();
        }

        T element = (T) elements[--top];
        elements[top] = null; // avoid memory waste
        return element;
    }

    // Show top element without removing
    public T peek() throws StackEmptyException {
        if (top == 0) {
            throw new StackEmptyException();
        }
        return (T) elements[top - 1];
    }

    // Return stack content as string
    public String list() {
        String str = "";
        for (int i = 0; i < top; i++) {
            str += elements[i];
            if (i < top - 1) str += ";";
        }
        return str;
    }
}