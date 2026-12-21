public class thiskey {
    String name;
    int age;

    thiskey(String name,int a){
        this.name=name;
        age=a;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args){
        thiskey s1=new thiskey("hello",14);
        s1.display();
    }
    
}
