import java.util.Scanner;
public class conditional {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a marks:");
        int marks=sc.nextInt();

        if(marks>=50){
            System.out.println("pass");

            if(marks>=80){
                System.out.println("distinction");
            }else{
                System.out.println("not distinction");
        }
    }else{
        System.out.println("fail"); 
    }
    System.out.println("congratulations");
    sc.close();

    }
}
    

