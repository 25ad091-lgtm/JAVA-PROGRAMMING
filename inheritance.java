
class Employee {
    String name = "Shruthi";
    int emp_id = 1234;
    double salary = 98765.980;

    void displaydetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + emp_id);
        System.out.println("Salary: " + salary);
    }
}

class Developer extends Employee {

}

class Manager extends Employee {

}

public class inheritance {
    public static void main(String[] args) {

        Developer d = new Developer();
        Manager m = new Manager();

        System.out.println("Developer Details:");
        d.displaydetails();

        System.out.println("\nManager Details:");
        m.displaydetails();
    }
}

