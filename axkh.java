class person{
    void learn(){
        System.out.println("person is learning");
    }
}
class manager extends person{
void manager(){
    System.out.println("manager is developing");
} 
}
class laber extends person{
    void laber(){
        System.out.println("laber is working");
    }
}
public class axkh{
    public static void main(String[] args){
        manager m= new manager();
        laber l= new laber();
    System.out.println("manager:");
    m.learn();
    m.manager();
    System.out.println("laber:");
    l.learn();
    l.laber();

    }
}