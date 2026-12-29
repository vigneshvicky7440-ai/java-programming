import java.util.*;
public class err8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> salary = new ArrayList<>();
        System.out.println("enter the salary");
        for(int i=0;i<5;i++){
            salary.add(sc.nextInt());
        }
        System.out.println("salary:"+salary);
        System.out.println(salary.size());
        System.out.println(salary.contains(25000));
        salary.set(2, 30000);
        System.out.println(salary);
    }
    
}
