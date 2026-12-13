
package model;

import enums.ProductCategory;
import java.math.BigDecimal;

public abstract class Product {

    private final Long id;
    private final String name;
    private BigDecimal price;
    private int quantity;

    protected Product(Long id, String name,
                      BigDecimal price, int quantity) {

        validateId(id);
        validateName(name);
        validatePrice(price);
        validateInitialQuantity(quantity);

        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Abstract methods

    public abstract BigDecimal calculateShippingCharges();

    public abstract ProductCategory getCategory();

    // Getters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Inventory operations

    public void addStock(int quantity) {

        validateRequestedQuantity(quantity);

        this.quantity = Math.addExact(
                this.quantity, quantity);
    }

    public void removeStock(int quantity) {

        validateRequestedQuantity(quantity);

        if (quantity > this.quantity) {
            throw new IllegalStateException(
                    "Insufficient stock");
        }

        this.quantity -= quantity;
    }

    public boolean checkAvailability(int quantity) {

        validateRequestedQuantity(quantity);

        return this.quantity >= quantity;
    }

    public boolean isInStock() {
        return this.quantity > 0;
    }

    // Price management

    public void updatePrice(BigDecimal newPrice) {

        validatePrice(newPrice);

        this.price = newPrice;
    }

    // Validation methods

    private static void validateId(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Product ID must be positive");
        }
    }

    private static void validateName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Product name cannot be null or blank");
        }
    }

    private static void validatePrice(BigDecimal price) {

        if (price == null || price.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Price must be greater than zero");
        }
    }

    private static void validateInitialQuantity(int quantity) {

        if (quantity < 0) {
            throw new IllegalArgumentException(
                    "Initial quantity cannot be negative");
        }
    }

    private static void validateRequestedQuantity(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Requested quantity must be positive");
        }
    }

    @Override
    public String toString() {
        return "id=" + id +
                ", name='" + name + '\'' +
                ", category=" + getCategory() +
                ", price=" + price +
                ", quantity=" + quantity;
    }
}
