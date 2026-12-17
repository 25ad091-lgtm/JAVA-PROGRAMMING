public class passbyvalue {
    static void sum(String s){ 
        s="hello";
        System.out.println("before:" + s);
    }
    public static void main(String[] args){
        String a="java";
        System.out.println("before method:" + a);
        sum(a);
        System.out.println("after method:" + a);
    }
    
}
