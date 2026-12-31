import java.util.*;
public class lambdaevenodd {
    public static void main(String[] args){
        ArrayList<Integer> num=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();
        for(int i=0;i<=n;i++){
            int s=sc.nextInt();
            num.add(s);
        }
        num.forEach(x ->{
            if(x%2==0){
                System.out.println("even");
            }else{
                System.out.println("odd");
            }

        });

    }
    
}
