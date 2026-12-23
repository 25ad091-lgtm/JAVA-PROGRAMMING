abstract class onlinepayment{
    //instance method
    double payment;
    //constructor
    onlinepayment(double payment){
        this.payment=payment;
    }
    //abstract method
    abstract void paymentstatus();
}
//child class 1
class upipayment extends onlinepayment{

    upipayment(){
        super(10000);
    }
    @Override
    void paymentstatus(){
        System.out.println("the amount is:"+payment);
        System.out.println("payment received successfully");
    }   
}
//child class 2
class creditcard extends onlinepayment{
    creditcard(){
        super(20000);
    }
    @Override
    void paymentstatus(){
        System.out.println("the amount is:" +payment);
        System.out.println("payment received successfully");
    }
}
//child class 3
class netbanking extends onlinepayment{
    netbanking(){
        super(8600-0);
    }
    @Override
    void paymentstatus(){
        System.out.println("the amount is:"+payment);
        System.out.println("payment received successfully");
    }
}
// main method
public class task4{
    public static void main(String[] args){
        onlinepayment p1=new upipayment();
        onlinepayment p2=new creditcard();
        onlinepayment p3=new netbanking();
        p1.paymentstatus();
        p2.paymentstatus();
        p3.paymentstatus();

    }
}