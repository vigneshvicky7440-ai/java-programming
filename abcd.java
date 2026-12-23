class animal{
    void eating(){
        System.out.println("animal is eating");
    }
}
class Dog extends animal{
    void sleep(){
        System.out.println("dog is sleeping");

    }
}
class puppy extends Dog{
    void playing(){
        System.out.println("puppy is playing");

    }
}
public class abcd {
    public static void main(String[] args){
        Dog d = new Dog();
        puppy p = new puppy();
        System.out.println("dog:"); 
        d.eating();
        d.sleep();
        System.out.println("puppy:");
        p.eating();
        p.sleep();
        p.playing();

    }   
}

