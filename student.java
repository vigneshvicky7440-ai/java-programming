public class student{
    int id;
    static void displayname(){
        System.out.println("Night Hunter");
    }
    void displayid(){
        System.out.println("enter id:"+id);
    }
    public static void main(String[] args){
        student.displayname();
        student s1 = new student();
        s1.id = 101;
        s1.displayid();

    }
    
}
