public class studentconstructor {
    String name="ABC";
    void display(){
        System.out.println(name);
    }
    void show(studentconstructor s){
        s.display();
    }
    void callDisplay(){
        show(this);
    }

    public static void main(String[] args){
        studentconstructor s1=new studentconstructor();
        s1.callDisplay();
}
}
