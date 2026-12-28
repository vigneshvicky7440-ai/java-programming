import java.util.Scanner;
import java.util.*;
public class errbala {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int balance = 5000;
        System.out.println("enter the amount to withdraw");
        int amount = sc.nextInt();
        if(amount<=0){
            throw new ArithmeticException("invalid amount");
        }
        else if(amount>balance){
            throw new ArithmeticException("insufficient balance");
        }
        else{
            balance = balance-amount;
            System.out.println(" remaining balance is: "+balance);
            sc.close();
        }
    }   
}
