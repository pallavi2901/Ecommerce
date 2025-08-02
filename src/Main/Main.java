package Main;

import Controller.ProductController;
import Model.Product;
import View.ProductView;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        ProductView view = new ProductView();
        ProductController controller = new ProductController(products, view);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Product Management Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product Name");
            System.out.println("4. Update Product Price");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter product ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    System.out.print("Enter product name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter product price: ");
                    double price = scanner.nextDouble();
                    Product p = new Product(id, name, price);
                    controller.addProduct(p);
                    break;

                case 2:
                    controller.showAllProducts();
                    break;

                case 3:
                    System.out.print("Enter product ID to update name: ");
                    int nameId = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    controller.updateProductName(nameId, newName);
                    break;

                case 4:
                    System.out.print("Enter product ID to update price: ");
                    int priceId = scanner.nextInt();
                    System.out.print("Enter new price: ");
                    double newPrice = scanner.nextDouble();
                    controller.updateProductPrice(priceId, newPrice);
                    break;

                case 5:
                    running = false;
                    System.out.println("Exiting Product Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
