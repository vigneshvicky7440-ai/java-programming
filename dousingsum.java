import java.util.Scanner;
public class dousingsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("--menu--");
            System.out.println("1. house");
            System.out.println("2. car");
            System.out.println("3. bike");
            System.out.println("4. cycle");
            System.out.println("0. exit");
            choice = sc.nextInt(); 
        } while (choice != 0);
        System.out.println("things");
        sc.close();
    }
}

