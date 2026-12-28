import java.util.Scanner;
public class exceptionhandling3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a password:");
        String password=sc.nextLine();
        if(password.length()<8){
            throw new IllegalArgumentException("Password must contain at least 8characters");
        }
        System.out.println("Password accepted");
        sc.close();


    }
    
}
