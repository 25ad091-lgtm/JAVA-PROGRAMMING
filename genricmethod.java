public class genricmethod {
    public static<T> void display(T value){
        System.out.println("values:" +value);
    }
    public static void main(String[] args){
        display(100);
        display("java program");
        display(45.37);
        display('a');
    }
}
