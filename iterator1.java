import java.util.*;
public class iterator1 {
    public static void main(String[] args){
        ArrayList<Integer> marks=new ArrayList<>();
        marks.add(12);
        marks.add(90);
        marks.add(23);
        marks.add(34);
        System.out.println(marks);
        //iteratior
        Iterator<Integer> a=marks.iterator();
        while(a.hasNext()){
            Integer num=a.next();
            if(num.equals(23)){
                a.remove();
            }

    }
    System.out.println("----updated----");
    System.out.println(marks);
    
}
}
