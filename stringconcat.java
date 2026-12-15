public class stringconcat {
    public static void main(String[] args){
        String name="java";
        String b="programming";
        System.out.println(b);
        System.out.println(name);
        name=name.concat(" " +b);
        System.out.println(name);
        System.out.println(name.length());
        //access index
        System.out.println(name.charAt(5));
    
    }
    
}
