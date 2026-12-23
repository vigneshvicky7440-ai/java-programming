class empoly{
        String name="vignesh";
        String id = "ai78892";
        int salary = 40000;
        void displaydetails(){
        System.out.print(name+" ");
        System.out.print(id+" ");
        System.out.println(salary);
        }
    }
    class developer extends empoly{
    }
    class manager extends empoly{
    }
public class empolyinherite {
    public static void main(String[] args){
        developer d = new developer();
        manager m= new manager();
        System.out.println("developer:");

        d.displaydetails();
        System.out.println("manager:");

        m.displaydetails();
    }

    
}
