import java.util.Scanner;
public class dowhile_shop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int choice;
        do{
            System.out.println("---welcome to our shop,these are the unique collections---");
            System.out.println("1.black-colour");
            System.out.println("2.Blue-colour");
            System.out.println("3.Navy-colour");
            System.out.println("4.Orange-colour");
            choice=sc.nextInt();
        } while(choice <= 4);
        sc.close();
    }
    
}
