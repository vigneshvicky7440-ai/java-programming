abstract class animal{
    abstract void start();
}
class dogg extends animal{
    @Override
    void start(){
        System.out.println("dog is barking");
    }
}
class cat extends animal{
    @Override
    void start(){
        System.out.println("cat is meowing");
    }
}

public class absabs {
    public static void main(String[] args){
        dogg d = new dogg();
        cat c = new cat();
        d.start();
        c.start();
    } 
}
