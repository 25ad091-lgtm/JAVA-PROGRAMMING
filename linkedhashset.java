
import java.util.*;

public class linkedhashset {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of movies:");
        int n = sc.nextInt();
        sc.nextLine();

        LinkedHashSet<String> s = new LinkedHashSet<>();

        // Get movie names
        for (int i = 1; i <= n; i++) {

            System.out.println("Enter a movie:");
            String movie = sc.nextLine();

            s.add(movie);
        }

        System.out.println("Original movies: " + s);

        // Iterator
        Iterator<String> a = s.iterator();

        while (a.hasNext()) {

            String b = a.next();

            if (b.equalsIgnoreCase("java")) {
                a.remove();
            }
        }

        System.out.println("After removing Java: " + s);

        System.out.println("Total movies: " + s.size());

        sc.close();
    }
}
