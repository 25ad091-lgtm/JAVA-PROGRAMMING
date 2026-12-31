import java.util.*;
public class withoutgenerics {
    public static void main(String[] args){
        ArrayList marks=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number of marks:");
        int n=sc.nextInt();
        for(int i=0;i<=n;i++){
            int m=sc.nextInt();
            sc.nextLine();
            System.out.println("string values:");
            String s=sc.nextLine();
            marks.add(m,s);
        }
        System.out.println(marks);
        
        }


    }
    

