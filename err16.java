import java.util.*;
public class err16 {
    public static void main(String[] args){
        HashSet<String> course = new HashSet<>();
        course.add("java");
        course.add("python");
        course.add("c++");
        course.add("javascript");
        System.out.println(course.size());
        System.out.println(course);
        System.out.println(course.remove("python"));
        System.out.println(course);
    }
    
}
