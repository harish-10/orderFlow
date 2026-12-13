
package model;

import enums.ProductCategory;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Grocery extends Product {

    private static final BigDecimal PERISHABLE_SHIPPING_CHARGE =
            BigDecimal.valueOf(150);

    private static final BigDecimal STANDARD_SHIPPING_CHARGE =
            BigDecimal.valueOf(50);

    private final LocalDate expiryDate;
    private final boolean perishable;

    public Grocery(Long id, String name,
                   BigDecimal price, int quantity,
                   LocalDate expiryDate, boolean perishable) {

        super(id, name, price, quantity);

        if (expiryDate == null ||
                expiryDate.isBefore(LocalDate.now())) {

            throw new IllegalArgumentException(
                    "Expiry date cannot be null or in the past");
        }

        this.expiryDate = expiryDate;
        this.perishable = perishable;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public boolean isPerishable() {
        return perishable;
    }

    @Override
    public ProductCategory getCategory() {
        return ProductCategory.GROCERY;
    }

    @Override
    public BigDecimal calculateShippingCharges() {

        return perishable
                ? PERISHABLE_SHIPPING_CHARGE
                : STANDARD_SHIPPING_CHARGE;
    }

    @Override
    public String toString() {
        return "Grocery{" +
                super.toString() +
                ", expiryDate=" + expiryDate +
                ", perishable=" + perishable +
                '}';
    }
}
