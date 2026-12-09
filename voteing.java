import java.util.Scanner;
public class voteing {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age:");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("enter your citizenship:");
        String citizenship = sc.nextLine();

        if (age >= 18) {
            System.out.println("eligible age");
            if("indian".equalsIgnoreCase(citizenship)){
                System.out.println("you have a citizenship so eligible to vote");
            }else{
                System.out.println("not eligible for vote");
            }
        }else{
            System.out.println("not elgible");
        }
        sc.close();

    }
    
}


    
    

