public class student1 {
    String name;
    int age;

    student1(){
        name="abs";
        age=19;

    }
    void display(){
        System.out.println("student_name:" +name);
        System.out.println("student_name:"+age);
    }
    public static void main(String[] args){
        student1 s1=new student1();
        s1.display();


    }
}
