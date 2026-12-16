import java.util.Scanner;
public class strings {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a string:");
        String a=sc.nextLine();
        //create a string builder
        StringBuilder sb=new StringBuilder(a);
        //insert
        sb.insert(2,'x');
        System.out.println(sb);
        //append
        sb.append("123");
        System.out.println(sb);
        //delete
        sb.delete(0,3);
        System.out.println(sb);
        //delete a particular character
        sb.deleteCharAt(2);
        System.out.println(sb);
        //replace
        sb.replace(1,3,"hii");
        System.out.println(sb);
        //reverse
        sb.reverse();
        System.out.println(sb);
        //length
        sb.length();
        System.out.println(sb);
        //particular character
        sb.charAt(1);
        System.out.println(sb);
        //capacity
        System.out.println(sb.capacity());
        
        //particular place change
        sb.setCharAt(2,'c');
        System.out.println(sb);
        sc.close();
    }
    
}
