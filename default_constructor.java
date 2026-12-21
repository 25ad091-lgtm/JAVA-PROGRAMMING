class default_constructor {
    String name;
    int age;

    //method
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args){
        default_constructor s1=new default_constructor();
        s1.display();
    }

    
}
