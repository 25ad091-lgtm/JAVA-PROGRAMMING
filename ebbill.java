import java.util.Scanner;
public class ebbill {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a bill:");
        double units=sc.nextDouble();
        double charge;

        if(units<=0){
            System.out.println("invalid");
        }
        else if(units<=100){
            charge=units*1.5;
            System.out.println("bills:" +(charge));
        }
        else if(units<=200){
            charge=units*2.5;
            System.out.println("bill:" +(charge));
        }
        else if(units<=300){
            charge=units*3.5;
            System.out.println("bill:" +(charge));
        }
        else{
            charge=units*5;
            System.out.println("bill:" +(charge));
            sc.close();

        }
        

    }
    
}
