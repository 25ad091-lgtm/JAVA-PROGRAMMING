public class butterflypyramid {
    public static void main(String[] args){
        int n=4;
        //upper part
        for(int i=1;i<=n;i++){
            //leftside
            for(int j=1;j<=i;j++){
                System.out.print("*");

            }
            //middle
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");

            }
            //right
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
        System.out.println();
        }
        //lower part
        for(int i=n-1;i>=1;i--){
        //leftside
            for(int j=1;j<=i;j++){
                System.out.print("*");
        }
            //middle
                for(int j=1;j<=2*(n-i);j++){
                    System.out.print(" ");
            }
            //lower
                for(int k=1;k<=i;k++){
                    System.out.print("*");
            }
        System.out.println();
        }
        
        }
    }

