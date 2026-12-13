
package model;

import enums.ProductCategory;
import java.math.BigDecimal;

public class Electronics extends Product {

    private static final BigDecimal FREE_SHIPPING_THRESHOLD =
            BigDecimal.valueOf(10000);

    private static final BigDecimal SHIPPING_CHARGE =
            BigDecimal.valueOf(200);

    private final int warrantyInMonths;
    private final String brand;

    public Electronics(Long id, String name,
                       BigDecimal price, int quantity,
                       int warrantyInMonths, String brand) {

        super(id, name, price, quantity);

        if (warrantyInMonths < 0) {
            throw new IllegalArgumentException(
                    "Warranty cannot be negative");
        }

        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException(
                    "Brand cannot be null or blank");
        }

        this.warrantyInMonths = warrantyInMonths;
        this.brand = brand;
    }

    public int getWarrantyInMonths() {
        return warrantyInMonths;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    public ProductCategory getCategory() {
        return ProductCategory.ELECTRONICS;
    }

    @Override
    public BigDecimal calculateShippingCharges() {

        return getPrice().compareTo(FREE_SHIPPING_THRESHOLD) >= 0
                ? BigDecimal.ZERO
                : SHIPPING_CHARGE;
    }

    @Override
    public String toString() {
        return "Electronics{" +
                super.toString() +
                ", brand='" + brand + '\'' +
                ", warrantyInMonths=" + warrantyInMonths +
                '}';
    }
}
