import java.util.Scanner;
public class error {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String pass = sc.nextLine();
        sc.close();
        if (pass.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters");
        } else {
            System.out.println("Password is valid");
        }
    }
}
