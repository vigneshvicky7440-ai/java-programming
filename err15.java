import java.util.*;
public class err15 {
    static class Student {
        int id;
        String name;
        int marks;
        Student(int id, String name, int marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }
    }
    static class nameComparator implements Comparator<Student> {
        public int compare(Student s1, Student s2) {
            return s1.name.compareTo(s2.name);
        }
    }
    public static void main(String[] args){
        List<Student> list = new ArrayList<>();
        list.add(new Student(101, "Zara", 85));
        list.add(new Student(102, "Aman", 92));
        Collections.sort(list, new nameComparator());
        for (Student s : list) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}
