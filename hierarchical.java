class milk{
    void display(){
        System.out.println("cow gives milk!");
    }
}
class curd extends milk{
    void healthy(){
        System.out.println("healthy curd is derived from milk");
    }

}
class panner extends milk{
    void protein(){
        System.out.println("protein panner is derived from milk");
    }
}
class hierarchical{
    public static void main(String[] args){
        curd c=new curd();
        panner p=new panner();

        c.display();
        c.healthy();

        p.display();
        p.protein();
    }

}

























public class hierarchical {





    
}
