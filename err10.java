import java.util.*;
public class err10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        LinkedList<String> movies = new LinkedList<>();
        for(int i=0;i<5;i++){
            movies.add(sc.nextLine());
        }
        System.out.println("display all movies: " + movies);
    }
}
