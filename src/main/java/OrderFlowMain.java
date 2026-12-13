import enums.ClothingSize;
import model.Clothing;
import model.Electronics;
import model.Grocery;
import model.Product;
import service.IProductCatalogueService;
import service.InMemoryProductCatalogueService;

import java.math.BigDecimal;
import java.time.LocalDate;

public class OrderFlowMain {

    public static void main(String[] args) {

        IProductCatalogueService catalogue =
                new InMemoryProductCatalogueService();

        // 1. Create products

        Product laptop = new Electronics(
                101L, "Laptop",
                BigDecimal.valueOf(65000), 5,
                24, "Dell");

        Product headphones = new Electronics(
                102L, "Headphones",
                BigDecimal.valueOf(2500), 10,
                12, "Sony");

        Product tShirt = new Clothing(
                103L, "T-Shirt",
                BigDecimal.valueOf(999), 20,
                ClothingSize.M, "Cotton");

        Product jacket = new Clothing(
                104L, "Jacket",
                BigDecimal.valueOf(3000), 8,
                ClothingSize.XL, "Polyester");

        Product milk = new Grocery(
                105L, "Milk",
                BigDecimal.valueOf(60), 30,
                LocalDate.now().plusDays(3), true);

        Product rice = new Grocery(
                106L, "Rice",
                BigDecimal.valueOf(1200), 15,
                LocalDate.now().plusDays(180), false);

        // 2. Add products to catalogue

        catalogue.addProduct(laptop);
        catalogue.addProduct(headphones);
        catalogue.addProduct(tShirt);
        catalogue.addProduct(jacket);
        catalogue.addProduct(milk);
        catalogue.addProduct(rice);

        // 3. Display catalogue

        printSection("PRODUCT CATALOGUE");

        catalogue.displayAllProducts();

        // 4. Display inventory summary

        printSection("INVENTORY SUMMARY");

        System.out.println("Total products: "
                + catalogue.countProducts());

        System.out.println("Total inventory value: "
                + catalogue.calculateTotalInventoryValue());

        // 5. Search by ID

        printSection("SEARCH BY ID");

        Product foundProduct = catalogue.findById(102L);

        displaySearchResult(foundProduct);

        // 6. Search by name

        printSection("SEARCH BY NAME");

        foundProduct = catalogue.findByName("jacket");

        displaySearchResult(foundProduct);

        // 7. Search nonexistent product

        printSection("SEARCH NONEXISTENT PRODUCT");

        foundProduct = catalogue.findById(999L);

        displaySearchResult(foundProduct);

        // 8. Remove laptop stock

        printSection("REMOVE LAPTOP STOCK");

        laptop.removeStock(3);

        System.out.println("Remaining laptop stock: "
                + laptop.getQuantity());

        // 9. Add headphone stock

        printSection("ADD HEADPHONE STOCK");

        headphones.addStock(5);

        System.out.println("Updated headphone stock: "
                + headphones.getQuantity());

        // 10. Attempt invalid stock removal

        printSection("INVALID STOCK REMOVAL");

        try {
            milk.removeStock(100);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Milk stock remains: "
                + milk.getQuantity());

        // 11. Update jacket price

        printSection("UPDATE PRODUCT PRICE");

        jacket.updatePrice(BigDecimal.valueOf(3500));

        System.out.println("Updated jacket price: "
                + jacket.getPrice());

        // 12. Check stock availability

        printSection("STOCK AVAILABILITY");

        System.out.println("Are 2 laptops available? "
                + laptop.checkAvailability(2));

        System.out.println("Are 5 laptops available? "
                + laptop.checkAvailability(5));

        System.out.println("Is laptop in stock? "
                + laptop.isInStock());

        // 13. Recalculate inventory value

        printSection("UPDATED INVENTORY VALUE");

        System.out.println("Total inventory value: "
                + catalogue.calculateTotalInventoryValue());

        // 14. Attempt duplicate product insertion

        printSection("DUPLICATE PRODUCT VALIDATION");

        try {
            catalogue.addProduct(laptop);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 15. Final catalogue summary

        printSection("FINAL CATALOGUE SUMMARY");

        System.out.println("Total products: "
                + catalogue.countProducts());

        System.out.println("Total inventory value: "
                + catalogue.calculateTotalInventoryValue());

        catalogue.displayAllProducts();
    }

    private static void printSection(String title) {

        System.out.println();
        System.out.println("========================================");
        System.out.println(title);
        System.out.println("========================================");
    }

    private static void displaySearchResult(Product product) {

        if (product == null) {
            System.out.println("Product not found");
            return;
        }

        System.out.println("Product found: "
                + product.getName());

        System.out.println(product);
    }
}