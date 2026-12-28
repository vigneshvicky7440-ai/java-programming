public class err2 {
    public static void main(String[] args){
        int totalAmount = 5000;
        int quantity = 0;
        try{
            System.out.println("order process started");
            try{
                int priceperItem = totalAmount/quantity;
                System.out.println("price per item is: "+priceperItem);
            }
            catch(ArithmeticException e){
                System.out.println("quantity is zero");
            }
            System.out.println("order details checked");
            int[] orderIds={101,102,103};
            System.out.println("orderId:"+orderIds[3]);
        }catch(Exception e){
            System.out.println("Error: unable to process order");

        }
        System.out.println("application is completed");
    }
    
}
