import java.util.HashSet;

public class Main {
    public static void main(String[] args)
    {
        HashSet<String> set=new HashSet<>();
        set.add("Apple");
        set.add("banana");
        set.add("cherry");
        set.add("Apple");
        set.add("Guava");
        set.add("Pomegranate");
        System.out.println("Hash set after additions "+set); // duplicate item will not reflect

        boolean containBanana=set.contains("banana");
        System.out.println("Hashset contant "+containBanana); // find item

        set.remove("cherry");
        System.out.println("Hash set after additions "+set);

        int size=set.size();
        System.out.println("size of hashset"+size);


        for (String element:set)
        {
            System.out.println(element);
        }
        set.clear();
        System.out.println("HashSet after additions"+set); // clear all element
         }
}