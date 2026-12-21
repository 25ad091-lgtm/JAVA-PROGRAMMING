public class accessmodifier {
    private int salary =9000;
    int age=23;
    protected String dept="cse";
    public String name="shruthi";
    public void displayDetails(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);

    }
    public static void main(String[] args){
        accessmodifier e=new accessmodifier();
        e.displayDetails();
        System.out.println("name:" +e.name);
        System.out.println("age:" +e.age);
        System.out.println("dept:" +e.dept);
        System.out.println("salary:" +e.salary);

    }
}
