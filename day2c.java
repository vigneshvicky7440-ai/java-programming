import java.util.Scanner;
public class day2c {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number1");
        System.out.println("enter the number2");
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        if (number1 > number2){
            System.out.println("number1 is largest");
        }else{
            System.out.println("number2 is largest");
        }
    }
    
}
