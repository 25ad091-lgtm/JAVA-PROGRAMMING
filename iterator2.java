
import java.util.*;

public class iterator2 {

    public static void main(String[] args) {

        ArrayList<String> name = new ArrayList<>();

        name.add("c");
        name.add("java");
        name.add("python");
        name.add("c++");
        name.add("javascript");

        System.out.println("Original list: " + name);

        ListIterator<String> a = name.listIterator();

        // Forward direction
        System.out.println("---- Forward ----");

        while (a.hasNext()) {

            String i = a.next();

            System.out.println(i);

            if (i.equals("python")) {
                a.remove();
            }
        }

        // Backward direction
        System.out.println("---- Backward ----");

        while (a.hasPrevious()) {

            String i = a.previous();

            System.out.println(i);
        }

        System.out.println("Updated list: " + name);
    }
}
