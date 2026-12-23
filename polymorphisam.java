class caculater{
    int add(int a,int b){
        return a+b;

    }
    int add(int a,int b,int c){
        return a+b+c;

    }
    double add(double a,double b){
        return a+b;

    }
    double add(double a,int b) {
        return a+b;

    }
    double add(double b,int a) {
        return b+a;
    }
}
public class polymorphisam {
    public static void main(String[] args){
        caculater sc = new caculater();
        System.out.println(sc.add(10,20));
        System.out.println(sc.add(10,20,30));
        System.out.println(sc.add(10.5,20.6));
        System.out.println(sc.add(20.7,30));
        System.out.println(sc.add(60,30.6));
    }

    
}
