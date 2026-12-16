public class build {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("hello");
        sb.insert(2,"xx");
        System.out.println(sb);
        sb.delete(1,3);
        System.out.println(sb);
        sb.deleteCharAt(2);
        System.out.println(sb);
        sb.replace(0,1,"x");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        sb.charAt(2);
        sb.setCharAt(2,'y');
        System.out.println(sb);
        sb.setCharAt(1,'z');
        System.out.println(sb);







    }
    
}
