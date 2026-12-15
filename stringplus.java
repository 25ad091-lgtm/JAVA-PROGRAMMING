public class stringplus {
    public static void main(String[] args){
        String num1="hello";
        String num2= "78";
        System.out.println(num1+ " " +num2);
        //string convert into upper and lower
        String str="    jaVA PROgramming:     ";
        String upper=str.toUpperCase();
        String lower=str.toLowerCase();
        String trimmed=str.trim();
        System.out.println(trimmed);
        System.out.println(upper);
        System.out.println(lower);
        //methods
        System.out.println(str.contains("java"));
        System.out.println(str.indexOf('a'));
        System.out.println(str.lastIndexOf('a'));
        System.out.println(str.startsWith("java"));
        System.out.println(str.endsWith("program"));
        //replace
        String sub="java,java,java";
        System.out.println(sub.replace("java" , "python"));
        System.out.println(sub.replaceFirst("java" , "python"));
        System.out.println(sub.replaceAll("java" , "python"));
        //split()
        String[] arr=sub.split(",");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

        
        

    }
    
}
