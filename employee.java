import java.util.Scanner;
public class employee {
    String name;
    long salary;

    void display(String str,long sal){
        System.out.println("--employeedetails---");
        System.out.println("employee_name:" +str);
        System.out.println("employee_salary:"+sal);

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        employee obj=new employee();
        System.out.println("enter a employee name:");
        String str=sc.nextLine();

        System.out.println("enter a salary:");
        long sal=sc.nextLong();

        obj.display(str,sal);
        sc.close();
        

    }
    
}
