import java.util.*;
public class javacollection {
    public static void main(String[] args){
        LinkedList<String> movies=new LinkedList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number of movies:");
        int n=sc.nextInt();
        System.out.println("enter movie name:");
        for(int i=0;i<=n;i++){
            movies.add(sc.nextLine());
        }
        System.out.println("movies:" +movies);
        movies.add(sc.nextLine());
        System.out.println(movies);
        movies.addFirst(sc.nextLine());
        System.out.println(movies);
        movies.addLast(sc.nextLine());
        System.out.println(movies);
        System.out.println(movies.getFirst());
        System.out.println( movies.getLast());
        System.out.println(movies.removeFirst());
        System.out.println(movies.removeLast());
        System.out.println(movies.peek());
        System.out.println(movies.poll());
        System.out.println(movies);
        System.out.println(movies.size());


    }
    
}
