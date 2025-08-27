import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {

        Deque<String> arrayDeque=new ArrayDeque<>();
        arrayDeque.addFirst("First");
        arrayDeque.addLast("Second");
        arrayDeque.addLast("Third");

        System.out.println("ArrayDeque"+arrayDeque);

        String removeFirst=arrayDeque.removeFirst();
        System.out.println("ArrayDeque"+arrayDeque);

        String removeLast=arrayDeque.removeLast();
        System.out.println("Remove Last"+arrayDeque);
        String peekItem=arrayDeque.peekFirst();
        System.out.println("Peek First"+arrayDeque);

        String peekLast=arrayDeque.peekLast();
        System.out.println("Peek Last"+arrayDeque);
    }
}