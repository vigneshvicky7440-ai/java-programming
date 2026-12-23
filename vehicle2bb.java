class vehicle{
    void start(){
        System.out.println("vehicale is starting");

    }
}
class car extends vehicle {
    @Override
    void start(){
        System.out.println("car is starting");

    }
}
class bike extends vehicle{
    @Override
    void start(){
        System.out.println("bike is starting");

    }
}
class bus extends vehicle{
    @Override
    void start(){
        System.out.println("bus is starting");
    }
}
public class vehicle2bb {
    public static void main(String[] args){
        car c = new car();
        bike b = new bike();
        bus t = new bus();
        c.start();
        b.start();
        t.start();

    }   
}
