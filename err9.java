import java.util.*;
public class err9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String[] arr =  a.split(" ");
        List<Integer> valid = new ArrayList<>();
        boolean hasInvalidInput = false;
        for(String num : arr){
            try{
                valid.add(Integer.parseInt(num));
            }catch(NumberFormatException e){
                hasInvalidInput = true;
                
            }
        }
        if(valid.isEmpty()){
            System.out.println("no valid integer to caculate average");
        }else{
            double sum = 0;
            for(int num : valid){
                sum += num;
            }
            double average = sum / valid.size();
            System.out.println("average:"+average);

    }
    sc.close();
}
}

