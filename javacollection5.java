//find the average for the given array if any string present means throw an error
import java.util.*;
public class javacollection5 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number:");
        String input=sc.nextLine();
        String[] numbers=input.split(" ");

        List<Integer>validNumbers=new ArrayList<>();
        boolean hasInvalidInput=false;

        for(String num:numbers){//for each
            try{
                validNumbers.add(Integer.parseInt(num));
            }catch(NumberFormatException e){
                hasInvalidInput=true;
            }
        }
        if(validNumbers.isEmpty()){
            System.out.println("no valid integers to calculate average");
        }
        else{
            double sum=0;
            for(int n:validNumbers){
                sum+=n;
            }
        double average=sum/validNumbers.size();
        System.out.println("average:"+average);
        
    

        }
    }
}

