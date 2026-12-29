import java.util.*;
public class javacollection4 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Double> salary=new ArrayList<>();
        System.out.println("no of employee:");
        int n=sc.nextInt();
        System.out.println("enter a salary:");
        for(int i=1;i<=n;i++){
            salary.add(sc.nextDouble());
        }
        System.out.println("salary is:" +salary);
        System.out.println("count:" +salary.size());
        System.out.println("contains:" +salary.contains(25000.0));
        salary.set(2,(sc.nextDouble()));
        System.out.println("final:" +salary);
        

    }
    
}
