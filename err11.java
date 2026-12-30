import java.util.*;
public class err11 {
    public static void main(String[] args){
        ArrayList<String> student = new ArrayList<>();
        student.add("akil");
        student.add("kumar");
        student.add("vicky");
        student.add("ram");

        Iterator<String> itr= student.iterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("siva")){
                itr.remove();
            }
        }
        System.out.println("update student list:");
        System.out.println(student);
    }
    
}
