public class taskevenodd {
    public static void main(String[] args){
        int[] arr={1,2,8,4,5,6};
        int count=0;
        int odd=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                count++;

            }else{
                odd++;
            }
        }
        System.out.println("even count:" +count);
        System.out.println("odd count:" +odd);

    }
    
}
