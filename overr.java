class payment{
    void pay(String mode, double amount){
        System.out.println("payment:"+amount+"via"+mode);

    }
}
class upipayment extends payment{
    @Override
    void pay(String mode, double amount){
        System.out.println("zero-fee upi"+amount+"via"+mode);
    }
}

public class overr {
    public static void main(String[] args){
        payment p = new payment();
        p.pay("upi",1000);
    }
    
}
