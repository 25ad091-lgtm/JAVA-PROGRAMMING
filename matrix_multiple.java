import java.util.Scanner;
public class matrix_multiple {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter a row for first matrix:");
        int first_row=sc.nextInt();
        System.out.print("enter a column for first matrix:");
        int first_column=sc.nextInt();
        System.out.print("enter a row for second matrix:");
        int second_row=sc.nextInt();
        System.out.print("enter a column for second matrix:");
        int second_column=sc.nextInt();

        //check first column and second row is equal or not
        if(first_column!=second_row){
            System.out.println("enter a valid input in first column and second row.");
            
        }else{
            int[][] A=new int[first_row][first_column];
            int[][] B=new int[second_row][second_column];
            int[][] C=new int[first_row][second_column];

        //get elements
        System.out.println("enter first matrix:");
        for(int i =0;i<first_row;i++){
            for(int j=0;j<first_column;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("enter second matrix:");
        for(int i =0;i<second_row;i++){
            for(int j=0;j<second_column;j++){
                B[i][j]=sc.nextInt();
            }
        }
        //multiplication
        for(int i =0;i<first_row;i++){
            for(int j=0;j<second_column;j++){
                C[i][j]=0;
                for(int k=0;k<first_column;k++){
                    C[i][j]+=A[i][k]*B[k][j];
                }
            }
        }
        System.out.println("matrix multiplication:");
        for(int i=0;i<first_row;i++){
            for(int j=0;j<second_column;j++){
                System.out.print(C[i][j] +" ");
            }
            System.out.println();
        }
        

    
}
sc.close();
}
}