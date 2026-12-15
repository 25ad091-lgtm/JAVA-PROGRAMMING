import java.util.Scanner;
public class largestarray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter rows:");
        int rows=sc.nextInt();
        System.out.println("enter columns:");
        int columns=sc.nextInt();
        //array initial
        int[][] arr=new int[rows][columns];
        //get input
        System.out.println("first element:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int max=arr[0][0];
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                if(arr[i][j] > max){
                    max=arr[i][j];

                }
            }
            
        }
        System.out.println("the largest is:" +max);
        sc.close();


    }
    
}
