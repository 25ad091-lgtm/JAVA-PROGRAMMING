import java.util.Scanner;
public class array{
public static void main(String[] args){
    //get input from the user
    Scanner sc= new Scanner(System.in);
    System.out.print("enter number of rows:");
    int rows=sc.nextInt();
    System.out.print("enter number of columns:");
    int columns=sc.nextInt();
    //2d array intialisation
    int[] [] array=new int[rows][columns];
    //get array elemnets
    System.out.println("enter array elements:");
    for(int i=0;i<rows;i++){
        for(int j=0;j<columns;j++){
            array[i][j]=sc.nextInt();
            
        }
    }
    //print
    System.out.println("2d array:");
    for(int i=0;i<rows;i++){
        for(int j=0;j<columns;j++){
            System.out.print(array[i][j] +" ");

        }
        System.out.println();
    }
    sc.close();
    }

}

