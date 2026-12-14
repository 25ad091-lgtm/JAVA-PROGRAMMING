import java.util.Scanner;
public class matrix_subtraction {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter number of elements in rows:");
        int rows=sc.nextInt();
        System.out.print("enter number of elements in column:");
        int columns=sc.nextInt();

        //2d array intial
        int[][] A=new int[rows][columns];
        int[][] B=new int[rows][columns];
        int[][] C=new int[rows][columns];
        System.out.println("enter first matrix");

        //traverse for first matrix
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                A[i][j]=sc.nextInt();
                
            }

        }
        //traverse for second matrix
        System.out.println("enter second matrix:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                B[i][j]=sc.nextInt();
            }

        }
        //addition
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                C[i][j]=A[i][j]-B[i][j];
            }

        }
        System.out.println("result:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                System.out.print(C[i][j] +" ");
            }
            System.out.println();
        }
        sc.close();
    

    }
    
}

    

