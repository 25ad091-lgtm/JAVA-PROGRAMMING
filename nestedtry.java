public class nestedtry {
    public static void main(String[] args){
        int totalAmount=8000;
        int quantity=2;
        try{
            System.out.println("-------order process started--------");
            try{
                int pricePerItem=totalAmount/quantity;
                System.out.println("price for items:" +pricePerItem);
            }
            catch(ArithmeticException e){
                System.out.println("error:quantity cannot be zero");
            }
            System.out.println("order details checked.");
            int [] orderIds={101,109,102};
            System.out.println("orderIds:"+orderIds[2]);
        }catch(Exception e){
            System.out.println("error:unable to process the order");
        }
        System.out.println("---------application completed------");
    }
}
