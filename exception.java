import java.util.Scanner;
import java.util.InputMismatchException;
public class exception {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("-----program started----");
        try{
            System.out.println("enter productprice:");
            double productprice=sc.nextDouble();

            System.out.println("enter a quantity:");
            int quantity=sc.nextInt();
            if(productprice<=0){
                throw new IllegalArgumentException("productprice must be greater than zero");
            }
            if(quantity<0){
                throw new IllegalArgumentException("quantity must be greater than zero");
            }
            if(quantity==0){
                System.out.println("Please selectbat least one product!");
            }
            else{
                double totalamount=productprice*quantity;
                System.out.println("total amount is:" +totalamount);
            }
        }
        catch(InputMismatchException e){
            System.out.println("invalid input:enter numbers only");
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("-----program ended----");
        }
        sc.close();

    }
}
        