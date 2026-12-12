import java.util.Scanner;
public class scannerfor_each {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a array size:");
        int num=sc.nextInt();//array creation
        int[] arr=new int[num];
        System.out.println("enter" + num +"numbers:");
        for(int i=0;i<num;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("array elements are:");
        for(int i=0;i<num;i++){
            System.out.println(arr[i]);

        }
        sc.close();


    }
    
}

