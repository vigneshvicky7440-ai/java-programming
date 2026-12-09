import java.util.Scanner;
public class day2e {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the leapyear");
        int leapyear = sc.nextInt();
        if (leapyear % 4== 0 &&  leapyear % 100!= 0){
            System.out.println("leapyear");
        }else{
            System.out.println("not a leapyear");
        }
    }
    
}