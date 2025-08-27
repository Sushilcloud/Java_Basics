import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args)
    {
        // creating a arraylist
        ArrayList<String> fruits=new ArrayList<String>();

        // adding element
        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add("Banana");

        System.out.println("First item="+fruits.get(0));

        // removing an element
        fruits.remove(0);
        for(String fruit:fruits)
        {
            System.out.println(fruit);
        }


        LinkedList<String> fruit1=new LinkedList<>();

        fruit1.add("Pomegranate");
        fruit1.add("Guava");
        fruit1.add("Litchi");
        fruit1.addFirst("Mango");
        fruit1.addLast("Banana");
        System.out.println("First in linked list"+fruit1.get(0));
        


    }
}