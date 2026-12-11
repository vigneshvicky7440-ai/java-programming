import java.util.Scanner;
public class ifcondition {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("enter your age");
            int age=sc.nextInt();
            if (age >= 18){
                System.out.println("you are a cricketer");
            }
        }
        
    }
    
}
