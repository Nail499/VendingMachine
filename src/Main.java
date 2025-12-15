import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Product[] products = {
                new Product(1, "Coca-Cola", 1.50, 5),
                new Product(2, "Pepsi", 1.40, 4),
                new Product(3, "Fanta", 1.45, 6),
                new Product(4, "Sprite", 1.45, 5),
                new Product(5, "Ice Tea", 1.60, 3),
                new Product(6, "Water", 0.80, 10),
                new Product(7, "Energy Drink", 2.50, 4),
                new Product(8, "Lemonade", 1.20, 6),
                new Product(9, "Orange Juice", 1.80, 5),
                new Product(10, "Apple Juice", 1.70, 5),
                new Product(11, "Chips Classic", 1.20, 7),
                new Product(12, "Chips Cheese", 1.30, 6),
                new Product(13, "Chocolate Milk", 1.90, 4),
                new Product(14, "Milk", 1.00, 8),
                new Product(15, "Biscuit", 1.00, 6),
                new Product(16, "Candy", 0.50, 12),
                new Product(17, "Wafer", 0.90, 7),
                new Product(18, "Croissant", 1.80, 5),
                new Product(19, "Chocolate Bar", 2.20, 4),
                new Product(20, "Cookies", 1.50, 6)
        };

        System.out.println("Salam, xos gelmissiniz!");

        while (true) {
            System.out.println("\n----- Mehsullarimiz -----");
            for (Product product : products) {
                System.out.println(product);
            }

            System.out.println("\nSecmek istediyiniz mehsulun ID sini daxil edin (0 - cixish): ");
            int choice = input.nextInt();

            if (choice == 0) {
                System.out.println("Sagolun! Proqram baglanir.");
                break;
            }

            if (choice >= 1 && choice <= products.length) {
                products[choice - 1].productBuy();
            } else {
                System.out.println("Yanlis ID daxil edildi!");
            }
        }
    }
}