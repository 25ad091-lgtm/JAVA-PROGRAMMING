import java.util.Scanner;
public class recursion {
    static int fact(int n){
        if(n==0||n==1){
            return 1;
        }
        return n*fact(n-1);

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int num=sc.nextInt();
        int result=fact(num);
        System.out.println(result);
        sc.close();
    }

    
}
