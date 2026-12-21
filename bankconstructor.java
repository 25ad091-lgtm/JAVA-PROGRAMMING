class bankconstructor {
    private double balance;
    public void deposit(double amount){           //method
        if(amount>0){
            balance = balance + amount;
            System.out.println("Amount deposited:"+amount);
        }else{
            System.out.println("Invalide deposit amount");
        }
    }
    public void withdraw(double amount){
        if(amount>0 && amount <=balance){
            balance = balance - amount;
            System.out.println("amount withdraw:"+amount);
        }else{
            System.out.println("Insufficient amount");
        }
    }
    public void displayBalance(){
        System.out.println("current balance:"+balance);
    }


    public static void main(String[] args){
        bankconstructor account = new bankconstructor();
        
        account.deposit(5000);
        account.withdraw(2000);
        account.displayBalance();

    }
}

