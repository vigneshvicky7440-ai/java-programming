import java.util.Scanner;
public class electriybill {
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("enter the units");
            int units = sc.nextInt();
            double bill ;
            if (units <=0){
                System.out.println("invalid units");
            }
            else if (units <=100){
                bill = units *1.5;
                System.out.println("bill"+ bill);
            }
            else if (units <=200){
                bill = units *2.5;
                System.out.println("bill"+ bill);
            }
            else if (units <=300){
                bill = units *4;
                System.out.println("bill"+ bill);
            }
            else{
                bill = units *5;
                System.out.println("bill"+ bill);
            }
        }
    }
    
}
