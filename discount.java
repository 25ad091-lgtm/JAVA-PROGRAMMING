import java.util.Scanner;
public class discount {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter purchase amount:");
        double purchase=sc.nextDouble();
        System.out.println("enter a membership type(Premium/Regular):");
        String type=sc.nextLine();
        sc.nextLine();
        if(purchase>=5000){
            if(type == "Premium"){
                double offer=purchase*(0.02);
                double total_premium=purchase-offer;
                System.out.println("offer:" +(offer));
                System.out.println("total_premium:" +(total_premium));

            }else{
                if(type == "Regular"){
                    double dis=purchase*(0.01);
                    double total_regular=purchase-dis;
                    System.out.println("discount:" +(dis));
                    System.out.println("total_regular:" +(total_regular));
            }
        else{
            if(purchase>=2000){
            double free=purchase*(0.05);
            double total3=purchase-free;
            System.out.println("free:" +(free));
            System.out.println("total:" +(total3));
            }else{
                System.out.println("no discount");
            }
        }
    }
}
sc.close();
    }
  
}





            
    

    



    

