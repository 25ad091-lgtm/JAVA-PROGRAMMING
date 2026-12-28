import java.util.Scanner;
public class exceptionhandling1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a accountbalance:");
        double balance=sc.nextDouble();
        System.out.print("enter a withdrawl amount:");
        double withdrawl=sc.nextDouble();
        try{
            System.out.println("-----program started-----");
            if(withdrawl>balance || withdrawl<=0){
                throw new IllegalArgumentException("error:invalid withdrawl amount");
            }
            double total=balance-withdrawl;
            System.out.println("total is:" +total);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("----program ended-----");
        }
    }
    
}
