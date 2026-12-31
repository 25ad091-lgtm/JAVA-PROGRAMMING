import java.util.function.BiFunction;
public class bifunction {
    public static void main(String[] args){
        BiFunction<Integer,Integer,Integer>add=(a,b)->a+b;
        int result=add.apply(57,67);
        System.out.println(result);


    }
    
}
