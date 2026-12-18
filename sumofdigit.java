import java.util.Scanner;
public class sumofdigit {
    static int  digits(int n){
        if(n==0){
            return 0;
        }else{
            return (n%10)+digits(n/10);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();
        System.out.println("sum of digits " +n+"is"+digits(n));
        sc.close();
    }
    
}
