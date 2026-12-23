abstract class vehicle{
    void start(){
        System.out.println("vehicle is starting");

    }
}
class car extends vehicle{
    void drive(){
        System.out.println("car is driving");
    }
}

public class absmv {
    public static void main(String[] args){
        car c = new car();
        c.start();
        c.drive();
    }
    
}
