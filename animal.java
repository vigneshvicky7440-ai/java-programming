class animall{
    void eat(){
        System.out.println("animal is eating ");
    }
}
class dog extends animall{
    void bark(){
        System.out.println("dog is barking");
    }
}
public class animal {
    public static void main(String[] args){
        dog d = new dog();
        d.eat();
        d.bark();
    } 
}
