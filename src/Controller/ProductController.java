package Controller;

import java.util.List;
import Model.Product;
import View.ProductView;
public class ProductController {
    private List<Product> products;
    private ProductView view;

    public ProductController(List<Product> products, ProductView view) {
        this.products = products;
        this.view = view;
    }

    public void addProduct(Product product) {
        products.add(product);
        view.printMessage("Product added successfully.");
    }

    public Product findProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void updateProductName(int id, String newName) {
        Product p = findProductById(id);
        if (p != null) {
            p.setName(newName);
            view.printMessage("Product name updated.");
        } else {
            view.printMessage("Product not found.");
        }
    }

    public void updateProductPrice(int id, double newPrice) {
        Product p = findProductById(id);
        if (p != null) {
            p.setPrice(newPrice);
            view.printMessage("Product price updated.");
        } else {
            view.printMessage("Product not found.");
        }
    }

    public void showAllProducts() {
        view.printAllProducts(products);
    }
}