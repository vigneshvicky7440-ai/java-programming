
import java.util.Scanner;

public class use {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter row: ");
        int row = sc.nextInt();

        System.out.print("Enter column: ");
        int column = sc.nextInt();

        int[][] a = new int[row][column];
        int[][] b = new int[row][column];
        int[][] c = new int[row][column];

        System.out.println("Enter first matrix:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter second matrix:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("Addition of two matrices:");

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
