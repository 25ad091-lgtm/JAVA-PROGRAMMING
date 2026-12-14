import java.util.Scanner;
public class multiplearrayscanner {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number of section:");
        int section=sc.nextInt();
        System.out.print("enter number of rows:");
        int rows=sc.nextInt();
        System.out.print("enter number of columns:");
        int columns=sc.nextInt();
        //intialisation
        int[][][] array = new int [section][rows][columns];
        //traverse
        for(int i=0;i<section;i++){
            for(int j=0;j<rows;j++){
                for(int k=0;k<columns;k++){
                    array[i][j][k]=sc.nextInt();
                    System.out.println();
                }
                System.out.println();
            }
        }
        System.out.println("enter array elements:");
        for(int i=0;i<section;i++){
            for(int j=0;j<rows;j++){
                for(int k=0;k<columns;k++){
                    System.out.print(array[i][j][k] +" ");
                }
                System.out.println();
            }
            System.out.println();
        }
        sc.close();

    }
    
}
