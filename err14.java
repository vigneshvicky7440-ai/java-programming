import java.util.*;
class Studentt implements Comparable<Studentt>{
    int id;
    String name;
    int marks;

    Studentt(int id, String name, int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    public int compareTo(Studentt s){
        return this.marks-s.marks;
    }
}
public class err14{
    public static void main(String[] args){
        ArrayList<Studentt> students = new ArrayList<>();
        students.add(new Studentt(101, "Alice", 85));
        students.add(new Studentt(102, "Bob", 90));
        students.add(new Studentt(103, "Charlie", 75));

        Collections.sort(students);

        System.out.println("Students sorted by marks:");
        for(Studentt s : students){
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}
