abstract class onlinepay{
    abstract void payment();
    int accountno;
    onlinepay(int accountno){
        this.accountno=accountno;
    }
} 
class upi extends onlinepay{
    @Override
    void payment(){
        System.out.println("upi payment");
    }
    upi(int accountno){
        super(accountno);
    }
}
class creditcard extends onlinepay{
    @Override
    void payment(){
        System.out.println("credit card payment");
    }
    creditcard(int accountno){
        super(accountno);
    }
}
class netbanking extends onlinepay{
    @Override
    void payment(){
        System.out.println("net banking payment");
    }
    netbanking(int accountno){
        super(accountno);
    }
}
public class netbank {
    public static void main(String[] args){
        upi u = new upi(1283456);
        creditcard c = new creditcard(78889012);
        netbanking n = new netbanking(378845678);
        u.payment();
        c.payment();
        n.payment();
    }    
}