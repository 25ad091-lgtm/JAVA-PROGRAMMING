import java.util.Scanner;
class Employee{
    String name;
    int employeeid;
    int salary;
    Employee(String name,int employeeid,int salary){
        this.name=name;
        this.employeeid=employeeid;
        this.salary=salary;
    }
}
class Manager extends Employee{
    int bonus;
    Manager(String name,int employeeid,int salary,int bonus){
        super(name,employeeid,salary);
        this.bonus=bonus;
    } 
    int  calculateToSalary(){
        return salary+bonus;
    }
    void displaydetails(){
        System.out.println("Employee Name:" +name);
        System.out.println("Employee ID:" +employeeid);
        System.out.println("basis salary:" +salary);
        System.out.println("bonus:" +bonus);
        System.out.println("Total salary:" +calculateToSalary());

    }
    
}
public class employee{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        int employeeid=sc.nextInt();
        int salary=sc.nextInt();
        int bonus =sc.nextInt();

        Manager m=new Manager(name,employeeid,salary,bonus);
        m.displaydetails();

    }
}