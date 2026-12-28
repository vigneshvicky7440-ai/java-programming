import java.util.Scanner;
public class errzero {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the product price");
        int quantity = sc.nextInt();
        if(quantity<=0){
            throw new IllegalArgumentException("invalid quantity");
        }
        System.out.print("enter the single product price:");
        int productPrice = sc.nextInt();
        int totalPrice = quantity*productPrice;
        System.out.println("total price is: "+totalPrice);
        sc.close();
    } 
}
