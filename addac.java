public class addac {
    static int sub(int a, int b){
        return a-b;
    }
    static int modelo(int a, int b, int c){
        return a%b%c;
    }
    static double add(double a, double b){
        return a+b;
    }
    public static void main(String[] args){
        System.out.println("sub:"+sub(12,9));
        System.out.println("modelo:"+modelo(12,5,15));
        System.out.println("add:"+add(45.5,45.89));

    }

}
