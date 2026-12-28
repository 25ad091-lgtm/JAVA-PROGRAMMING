public class exceptionarray {
    public static void main(String[] args){
        int a=12;
        int b=0;
        int marks[]={5,2,3,4,5};
        try{
            int result=a/b;
            System.out.println(result);
        }
        catch(ArithmeticException e){
            System.out.println("cannot divide by zero");
        }

        System.out.println("program completed task 1");

        try{
            System.out.println(marks[2]);
        }
        
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("invalid array index");
        }
        System.out.println("program completed task 2");
    }
    
}
