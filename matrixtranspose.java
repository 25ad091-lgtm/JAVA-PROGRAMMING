import java.util.Scanner;
public class matrixtranspose {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //input
        System.out.print("enter no of rows:");
        int rows=sc.nextInt();
        System.out.print("enter no of columns:");
        int columns=sc.nextInt();
        //initialisation
        int[][]transpose=new int[columns][rows];
        int[][] array=new int[rows][columns];

        System.out.println("the elements are:");

        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                array[i][j]=sc.nextInt();
            }
        }
        //original
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                transpose[j][i]= array[i][j];
            }
        }
        System.out.println("the transpose is:");
        for(int i=0;i<columns;i++){
            for(int j=0;j<rows;j++){
                System.out.print(transpose[j][i] +" ");
            }
            System.out.println();
        }
        sc.close();



    }
    
}
