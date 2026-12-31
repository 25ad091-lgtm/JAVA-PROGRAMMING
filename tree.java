class Employee {

    String name = "Shruthi";
    int id = 101;
    double salary = 25000;

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Salary: " + salary);
    }
}

public class tree {

    public static void main(String[] args) {

        Employee e = new Employee();

        e.display();
    }
}