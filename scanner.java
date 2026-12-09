import java.util.Scanner;
public class scanner {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the name");
        String name=sc.nextLine();
        
        System.out.println("Enter the second age");
        int age=sc.nextInt();

        System.out.println("enter the marks");
        double marks=sc.nextDouble();

        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        
        sc.close();
        
    }
}
