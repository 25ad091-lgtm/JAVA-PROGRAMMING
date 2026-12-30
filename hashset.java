import java.util.HashSet;
import java.util.*;

public class hashset {
    public static void main(String[] args){
        HashSet<String> courses=new HashSet<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no of course:");
        int n=sc.nextInt();
        sc.nextLine();
        for(int i=1;i<=n;i++){
            System.out.println("enter a course:");
            String course=sc.nextLine();
            courses.add(course);
        }
        Iterator<String> s=courses.iterator();
        while(s.hasNext()){
            String course=s.next();
            if(course.equalsIgnoreCase("java")){
                s.remove();
        }
    }
        System.out.println(courses);
        System.out.println(courses.size());
        sc.close();
    }
}
