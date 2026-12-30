import java.util.*;
public class err12 {
    public static void main(String[] args){
        ArrayList<String> sub = new ArrayList<>();
        sub.add("java");
        sub.add("python");
        sub.add("c");
        sub.add("python");
        sub.add("c++");
        Iterator<String> itr= sub.iterator();
        while(itr.hasNext()){
            String stu= itr.next();
        }
        System.out.println(sub);

        ListIterator<String> listItr = sub.listIterator();
        ArrayList<String> newList = new ArrayList<>();
        while(listItr.hasNext()){
            String stu = listItr.previous();

            newList.add(stu);
        }
        System.out.println(newList);
    }
 }

