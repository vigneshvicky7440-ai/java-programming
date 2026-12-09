import java.util.Scanner;
public class nextedif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks");
        int marks = sc.nextInt();
        if (marks >= 35){   
            System.out.println("pass");
        }
            if (marks >= 80 ){
            System.out.println("good");
       }    else if (marks >= 55){
        
        System.out.println("average");
        }else{
            System.out.println("fail");
        }
    }
}
