class payment{
    //instance method
    double amount;
    //constructor
    payment(double amount){
        this.amount=amount;
    }
    void processPayment(){
        System.out.println("payment processing");
    }
}
class UPIPayment extends payment{
    UPIPayment(double amount){
        super(amount);
    } 
    @Override
    void processPayment(){
        System.out.println("UPI Payment");
        System.out.println("Amount:" +amount);
        System.out.println("Payment completed using UPI");
    }
}
class CreditCardPayment extends payment{
    CreditCardPayment(double amount){
        super(amount);
    }
    @Override
    void processPayment(){
        System.out.println("Credit Card Payment");
        System.out.println("Amount:" +amount);
        System.out.println("Payment completed using Credit Card");
    }
}
class CashPayment extends payment{
    CashPayment(double amount){
        super(amount);
    }
    
    @Override
    void processPayment(){
        System.out.println("Cash Payment");
        System.out.println("Amount:" +amount);
        System.out.println("Payment completed using cash payment");
    }
}
public class Main{
    public static void main(String[] args){
        payment p1=new UPIPayment(4000);
        payment p2=new CreditCardPayment(39000);
        payment p3=new CashPayment(3889);
        p1.processPayment();
        p2.processPayment();
        p3.processPayment();
       
        
        
        
    }
}