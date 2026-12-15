
import java.util.HashSet;

public class m5q7 {
    public static void main(String[] args) {

        // Create a HashSet
        HashSet<String> set = new HashSet<>();

        // Add elements
        set.add("Java");
        set.add("Python");
        set.add("C");
        set.add("Java"); // Duplicate element
        set.add("C++");

        // Display HashSet
        System.out.println("HashSet Elements: " + set);

        // Iterate through HashSet
        System.out.println("Iterating HashSet:");

        for (String element : set) {
            System.out.println(element);
        }
    }
}
