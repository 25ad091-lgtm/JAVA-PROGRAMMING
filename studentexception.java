import java.util.Scanner;
class invalidMarksException extends Exception{
    invalidMarksException(String message){
        super(message);
    }
}
public class studentexception{
    static void check(int marks)throws invalidMarksException{
        if(marks<0){
            throw new invalidMarksException("enter greater than 0");
        }
        if(marks>100){
            throw new invalidMarksException("enter less than 100");
        }
        if(marks>=35){
            System.out.println("pass");
        }else{
            System.out.println("fail");
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a marks:");
        int marks=sc.nextInt();
        try{
            System.out.println("-----program started----");
            check(marks);
        }
        catch(invalidMarksException e){
            System.out.println("error:"+e.getMessage());
        }
        System.out.println("----program executed successfully---");
    }
}