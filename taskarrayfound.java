public class taskarrayfound {
    public static void main(String[] args){
        int[] arr={10,20,3,4,50,78};
        int n=3;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==n){
                System.out.println("element found");
                System.out.println(i);
            }
    }
    
}
}
