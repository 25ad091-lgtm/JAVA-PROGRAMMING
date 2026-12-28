import java.util.Scanner;
public class productexception {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter product quantity:");
        int quantity=sc.nextInt();
        System.out.print("enter a price for one product:");
        int price=sc.nextInt();
        if(quantity<=0){
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        double total=quantity*price;
        System.out.println("total amount is:" +total);
    }
    
}
