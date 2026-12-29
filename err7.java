import java.util.*;
public class err7 {
    public static void main(String[] args){
        List<String> items = new ArrayList<String>();
        items.add("pen");
        items.add("pencil");
        items.add("eraser");
        items.add("sharpener");
        items.add("notebook");
        items.add("marker");
        items.add("book");
        items.add("bag");
        System.out.println("display element :" + items);
        items.set(1,"scale");
        System.out.println("display element :" + items);
        if(items.contains("book")){
            System.out.println("book is present");
        }
        else{
            System.out.println("book is not present");
        }
        items.remove("bag");
        System.out.println("display element :" + items);




    }
    
}
