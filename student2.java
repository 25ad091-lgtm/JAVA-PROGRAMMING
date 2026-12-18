public class student2 {
    String name;
    int age;

    student2(String n,int a){
        name=n;
        age=a;
    }
    void display(){
        System.out.println("student name:" +name);
        System.out.println("student age:"+age);
    }
    public static void main(String[] args){
        student2 s1=new student2("abc",21);
        student2 s2=new student2("cdf",34);

        s1.display();
        s2.display();
    }
    
}
