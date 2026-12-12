public class LCM {
    public static void main(String[] args){
        int a=12;
        int b=18;
        int max=Math.max(a,b);
        for(int i=max;i>=1;i--){
            if(a%i==0&&b%i==0){
                System.out.println("LCM:" +i);
                break;
            }
        }
    }
    
}

    

