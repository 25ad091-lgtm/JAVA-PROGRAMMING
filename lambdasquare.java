import java.util.function.Function;
public class lambdasquare {
    public static void main(String[] args){
        Function<Integer,Integer>Calculate=number->{
            int square=number*number;
            return square;
        };
        int result=Calculate.apply(6);
        System.out.println("square:" +result);
    }
    
}
