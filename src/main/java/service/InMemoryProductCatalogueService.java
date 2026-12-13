package service;

import model.Product;

import java.math.BigDecimal;
import java.util.Objects;

public class InMemoryProductCatalogueService implements IProductCatalogueService{
    private static final int MAX_CAPACITY = 10;

    private final Product[] products =
            new Product[MAX_CAPACITY];

    private int count;

    @Override
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException(
                    "Product cannot be null");
        }

        if (findById(product.getId()) != null) {
            throw new IllegalArgumentException(
                    "Product with ID " + product.getId()
                            + " already exists");
        }

        if (count >= products.length) {
            throw new IllegalStateException(
                    "Product catalogue is full");
        }
        products[count] = product;
        count++;
    }

    @Override
    public Product findById(Long id) {
        if (id == null || id <= 0){
            throw new IllegalArgumentException("Provide correct product id");
        }
        for (int i = 0; i < count; i++) {
            if (Objects.equals(products[i].getId(), id)) {
                return products[i];
            }
        }
        return null;
    }

    @Override
    public Product findByName(String name) {
        if ( name == null || name.isBlank()){
            throw new IllegalArgumentException("Please provide valid product name");
        }
        for (int i = 0; i < count; i++) {
            if(products[i].getName().equalsIgnoreCase(name)){
                return products[i];
            }
        }
        return null;
    }

    @Override
    public void displayAllProducts() {
        if (count == 0){
            System.out.println("No products available in the catalogue.");
            return;
        }
        for (int i = 0; i < count; i++) {
            Product product = products[i];
            System.out.println(product);
            System.out.println("shipping charges: " + product.calculateShippingCharges());
            System.out.println();
        }
    }

    @Override
    public BigDecimal calculateTotalInventoryValue() {
        BigDecimal totalInventoryValue = BigDecimal.ZERO;
        for ( int i =0; i < count ; i++){
            Product product = products[i];
            BigDecimal totalValue = product.getPrice().multiply(BigDecimal.valueOf(product.getQuantity()));
            totalInventoryValue = totalInventoryValue.add(totalValue);
        }
        return totalInventoryValue;
    }

    @Override
    public int countProducts() {
        return count;
    }
}
