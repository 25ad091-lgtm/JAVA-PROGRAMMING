class employee{
    void calculate_bonus(double salary){
        System.out.println("employee salary:" +salary);
    }
}
class manager extends employee{
    @Override
    void calculate_bonus(double salary){
        double bonus=salary*25/100;
        double total_salary=bonus+salary;
        System.out.println("Salary is:" +salary);
        System.out.println("bonus is:" +bonus);
        System.out.println("total amount is:" +total_salary);
    }
}
public class task3{
    public static void main(String[] args){
        employee e=new employee();
        manager m=new manager();
        m.calculate_bonus(10000);

}
}