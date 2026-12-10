import java.util.Scanner;
public class breakfor {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a movie name:");
        int choice=sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("leo");
                break;
            case 2:
                System.out.println("singam");
                break;
            case 3:
                System.out.println("kanjana");
                break;
            case 4:
                System.out.println("theri");
                break;
            default:
                System.out.println("invalid");
                break;
           

        }
        sc.close();
       
    }
        
    }

    
