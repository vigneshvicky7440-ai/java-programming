import java.util.Scanner;
public class err3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int age = sc.nextInt();
        if(age<18){
            throw new ArithmeticException("not valid");
        }
        System.out.println("welcome to vote");
        sc.close();
    }

    
}
