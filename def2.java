import java.util.Scanner;
public class def2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("enter"+n+"numbers:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("array elements are:");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        sc.close();

    }
}
