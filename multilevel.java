class restaurant{
    String hotel_name="ABC restaurant";
    int server_id;
    String customer_ordered_food="sambar rice";
    void display(){
        System.out.println(hotel_name);
        System.out.println(server_id);
        System.out.println(customer_ordered_food);
    }
}
class server extends restaurant{
    server(){
        server_id=43;
    }
    void serverdisplay(){
        System.out.println("thanks for your ordered");
    }
}
class customer extends server{
    customer(){
        customer_ordered_food="curd rice";
    }
    void customerdisplay(){
        System.out.println("i need to change sambar rice to curd rice.");
    }
}
public class multilevel{
    public static void main(String[] args){
        server s=new server();
        customer c=new customer();
        s.display();

        s.serverdisplay();
        c.display();
        c.customerdisplay();
        System.out.println("ok! this is your order ,have it");
    }
}