import java.util.Scanner;
public class day2d {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number1");
        System.out.println("enter the number2");    
        System.out.println("enter the number3");
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        int number3 = sc.nextInt();
        if (number1 > number2 ){
            if (number1 > number2) 
                System.out.println("number1 is largest");
        }else if (number2 > number1) {
            if (number1 > number3) 
                System.out.println("number2 is largest");
        }else{
            System.out.println("number3 is largest");
            

        }
    }
  

    
}
