public class genericmethod2 {
    public static <T,K,U> void display(T name,K age,U marks){
        System.out.println("Student name:" +name);
        System.out.println("Student age:" +age);
        System.out.println("Student marks:" +marks);
    }
    public static void main(String[] args){
        display("java",14,65);
        display("python",15,87);
        display("comoo",15,56);
        display("mooo",14,78);
    }
    
}
