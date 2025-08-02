/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import java.util.*;
import Model.Product;
/**
 *
 * @author K.pallavi
 */
public class ProductView {
    public void printProduct(Product product) {
        System.out.println(product.toString());
    }

    public void printAllProducts(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products available.");
        } else {
            System.out.println("All Products:");
            for (Product p : products) {
                printProduct(p);
            }
        }
        System.out.println("---------------------------");
    }

    public void printMessage(String message) {
        System.out.println(message);
    }
}

