import java.util.*;
public class javacollection3 {
    public static void main(String[] args){
        List<String> shopping=new ArrayList<>();
        shopping.add("lipstrick");
        shopping.add("eyeliner");
        shopping.add("kajal");
        shopping.add("bangle");
        shopping.add("ring");
        shopping.add("earring");
        System.out.println("product are:" +shopping);
        shopping.set(1,"lipbalm");
        System.out.println("the upadate are:"+shopping);
        System.out.println("element exist or not:" +(shopping.contains("ring")));
        System.out.println("remove:" +(shopping.remove(3)));
        System.out.println("product:" +shopping);

    }
    
}
