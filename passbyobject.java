class student{
    String name;
    
}
public class passbyobject {
    static void changeobject(student s){
        s.name="hello";
    }
    static void main(String[] args){
        student s1 = new student();
        s1.name="bye!!";
        System.out.println("befor:" +s1.name);
        changeobject(s1);
        System.out.println("after :" +s1.name);

    }
}
