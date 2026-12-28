import java.util.Scanner;
public class exceptionhandling5 {
    static void divide(double a,double b)throws Exception{
        if(b==0){
            throw new ArithmeticException("invalid input");
        }
        System.out.println("the number is:" +(a/b));
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number for a:");
        double a=sc.nextDouble();
        System.out.print("enter a number for b:");
        double b=sc.nextDouble();
        try{
            divide(a,b);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();


    }
    
}
