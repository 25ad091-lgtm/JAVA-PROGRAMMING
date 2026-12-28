import java.util.Scanner;
public class exceptionhandling2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a withdrawl amount:");
        double withdrawl=sc.nextDouble();
        System.out.print("enter a balance amount:");
        double balance=sc.nextDouble();
        if(withdrawl<=0){
            throw new IllegalArgumentException("Inavlid withdrawl amount");
        }
        if(withdrawl>balance){
            throw new IllegalArgumentException("invalid balance");
        }
        balance=balance-withdrawl;
        System.out.println(balance);
    }
    
}
