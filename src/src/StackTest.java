public class StackTest {

    public static void main(String[] args) {

        try {

            Stack<Integer> intStack = new Stack<>(2);
            intStack.push(10);
            intStack.push(20);
            System.out.println("Integer Pop: " + intStack.pop());


            Stack<String> stringStack = new Stack<>(2);
            stringStack.push("Hallo");
            stringStack.push("Welt");
            System.out.println("String Peek: " + stringStack.peek());


            Stack<Double> doubleStack = new Stack<>(2);
            doubleStack.push(3.14);
            System.out.println("Double Liste: " + doubleStack.list());

        } catch (Exception e) {
            System.out.println("Fehler: " + e);
        }
    }
}