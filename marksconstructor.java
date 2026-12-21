public class marksconstructor {
    private int mark=98;
    public void displayMarks(){
        System.out.println("student marks:" +mark);
    }
    static void main(String[] args){
        marksconstructor s1=new marksconstructor();
        s1.displayMarks();
        int mark=105;
        System.out.println("the student mark is:" + mark);

    }
    
}
