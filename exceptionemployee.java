import java.util.Scanner;
public class exceptionemployee {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("-----program started-----");
            double bonus=0;
            double salary=0;
            try{
                System.out.print("enter a salary:");
                salary=sc.nextDouble();
                System.out.print("enter a bonus:");
                bonus=sc.nextDouble();
                double totalsalary=salary+bonus;
                System.out.println(salary);
            }
            catch(Exception e){
                System.out.println("invalid input");
                throw e;
            }
            System.out.println("----task 1 completed----");
            System.out.println("---employee details----");
            double totalsalary=salary+bonus;
            System.out.println(totalsalary);
        }catch(Exception e){
            System.out.println("error:invalid employee details");
        }
        System.out.println("----task 2 completes-----");
        sc.close();

    }
    
}
