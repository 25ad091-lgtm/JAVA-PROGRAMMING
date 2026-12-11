import java.util.Scanner;
public class armstrong {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("entera number:");
        int num=sc.nextInt();
        int original=num;
        int temp=num;
        int sum=0;
        int count=0;
        if(num<1){
            System.out.println("not an armstrong");
        }
        else{
            do{
                count++;
                temp=temp/10;
            }while(temp!=0);{
                temp=num;
            }
        while(temp !=0){
            int digit=temp%10;
            sum=sum+(int)Math.pow(digit,count);
            temp=temp/10;
        }
        if(sum == original){
            System.out.println(original + " is a armstrong number");
        }else{
            System.out.println(original +" is not a armstrong number");
        }


            
            


            }
        }


    }
    
