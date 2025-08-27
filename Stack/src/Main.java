import java.util.Stack;

public class Main {
    public static void main(String[] args)
    {
        Stack<String> stack=new Stack<>();
        stack.push("First");
        stack.push("second");
        stack.push("Third");

        System.out.println("Stack"+stack);
        System.out.println("First item"+stack.peek()); //output third

        String removeElement=stack.pop();
        System.out.println("Pop"+removeElement);
        String topElement=stack.pop();
        System.out.println("Pop"+topElement);


        int position=stack.search("fourth");
        System.out.println("Position of first"+position);
        stack.push("fourth");
        stack.push("fifth");
        System.out.println("Stack"+stack);
        System.out.println("Position of first"+position);
    }
}