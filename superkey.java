class fruit{
    String name = "mango";
}
class apple extends fruit{
    String name = "apple juice";
    void display(){
        System.out.println(name);
        System.out.println(super.name);

    }
}
public class superkey {
    public static void main(String[] args){
    apple a= new apple();
    a.display();

    
}
}

