public class bank {
    String name;
    int accno;
    int balance;
    void displayall(){
        System.out.println("enter name:"+name);
        System.out.println("enter accno:"+accno);
        System.out.println("enter balance:"+balance);
    }
    public static void main(String[] args){
        bank s1 = new bank();
        s1.name="vicky";
        s1.accno=778908;
        s1.balance=1000;
        s1.displayall();
    }
    
}
