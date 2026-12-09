import java.util.Scanner;
public class scanner{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter your food:");
        String food=sc.nextLine();

        System.out.println("Enter your price:");
        int price=sc.nextInt();

        System.out.println("enter your quantity:");
        int quantity=sc.nextInt();

        System.out.println("Enter GST:");
        float gst=sc.nextFloat();

        System.out.println("Enter your discount:");
        float discount=sc.nextFloat();
        
        float total =(price*quantity)+gst-discount;


        System.out.println(food);
        System.out.println(price);
        System.out.println(quantity);
        System.out.println(gst);
        System.out.println(discount);

        System.out.println("total amount is:");
        System.out.println(total);



    sc.close();
    }
    
}
