import java.util.*;
public class sortingcollection {
    public static void main(String[] args){
        ArrayList<Integer> marks=new ArrayList<>();
        marks.add(85);
        marks.add(54);
        marks.add(25);
        marks.add(34);
        marks.add(67);
        System.out.println(marks);
        //ascending order
        Collections.sort(marks);
        System.out.println("ascending order:");
        System.out.println(marks);
        //descending order
        Collections.sort(marks,Collections.reverseOrder());
        System.out.println("descending order:");
        System.out.println(marks);

        
    }
    
}
