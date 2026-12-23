class student {
    int add(int a,int b){
        return a+b;

    }
    double average(double a,double b){
        return (a+b)/2;

    }
}
public class stdclu1 {
    public static void main(String[] args){
        student s = new student();
        System.out.println(s.add(25,30));
        System.out.println(s.average(42.6,39.5));
    }

    
}
