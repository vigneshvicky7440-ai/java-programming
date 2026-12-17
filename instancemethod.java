public class instancemethod {
    String name;
    int rollno;
    int marks;
    void displayall(){
        System.out.println("enter name :"+name);
        System.out.println("enter rollno :"+rollno);
        System.out.println("enter marks :"+marks);
    }
    public static void main(String[] args){
        instancemethod s1 = new instancemethod();
        s1.name = "abc";
        instancemethod s2 = new instancemethod();
        s1.rollno = 101;
        instancemethod s3 = new instancemethod();
        s1.marks = 90;
        s1.displayall();

    }
    
}
