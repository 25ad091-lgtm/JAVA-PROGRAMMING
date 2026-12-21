public class employeedetails {
    String name;
    Long amount;

    employeedetails(String name,Long a){
        this.name=name;
        amount=a;
    }
    void display(){
        System.out.println("employee name is:" +name);
        System.out.println("employee salary is:" +amount);
    }
    public static void main(String[] args){
        employeedetails emp1=new employeedetails("sfg",56787L);
        employeedetails emp2=new employeedetails("udfg",56007L);
        
        emp1.display();
        emp2.display();


    }
}
