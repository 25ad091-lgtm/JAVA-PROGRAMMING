public class staticinstance {
    String name;
    //static methood
    static void food(){
        System.out.println("welcome all!");
    }
    //instance method
    void displayname(){
        System.out.println("student name:" +name);
    }
        public static void main(String[] args){
            //static call
            staticinstance.food();
            //instance call
            staticinstance s1=new staticinstance();
            s1.name="shruthi";
            s1.displayname();
        

    }
    
}

