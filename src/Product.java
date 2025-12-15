import java.util.Scanner;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;


    Scanner input = new Scanner(System.in);

   public String toString(){
       return "ID: " + id +
               ", Ad: " + name +
               ", Qiymət: " + price +
               ", Say: " + quantity;
   }


   public void productBuy(){
       System.out.println("Zehmet olmasa mehsulun sayin qeyd edersiniz : ");
       int quantity=input.nextInt();
       if(this.quantity>=quantity){
           double cost = Math.round(quantity * price * 100.0) / 100.0;;
           System.out.println("Mebleg : " + cost);
           System.out.println("Odenisi daxil edin : ");
           double paid = input.nextDouble();
           if(paid>cost){
               double change = paid-cost;
               System.out.printf("Qaliq pul: %.2f%n", change);

           } else if (paid==cost) {
               System.out.println("Odenis ugurla tamamlandi");

           }else{
               System.out.println("Meblegi duzgun daxil edin.");
               return;
           }
           this.quantity-=quantity;
       }else {
           System.out.println("Kifayət qədər məhsul yoxdur. Mövcud say: " + this.quantity);
       }

   }



    public  Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}
