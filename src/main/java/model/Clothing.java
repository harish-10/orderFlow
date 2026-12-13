
package model;

import enums.ClothingSize;
import enums.ProductCategory;
import java.math.BigDecimal;

public class Clothing extends Product {

    private static final BigDecimal FREE_SHIPPING_THRESHOLD =
            BigDecimal.valueOf(2000);

    private static final BigDecimal SHIPPING_CHARGE =
            BigDecimal.valueOf(100);

    private final ClothingSize size;
    private final String material;

    public Clothing(Long id, String name,
                    BigDecimal price, int quantity,
                    ClothingSize size, String material) {

        super(id, name, price, quantity);

        if (size == null) {
            throw new IllegalArgumentException(
                    "Clothing size cannot be null");
        }

        if (material == null || material.isBlank()) {
            throw new IllegalArgumentException(
                    "Material cannot be null or blank");
        }

        this.size = size;
        this.material = material;
    }

    public ClothingSize getSize() {
        return size;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public ProductCategory getCategory() {
        return ProductCategory.CLOTHING;
    }

    @Override
    public BigDecimal calculateShippingCharges() {

        return getPrice().compareTo(FREE_SHIPPING_THRESHOLD) >= 0
                ? BigDecimal.ZERO
                : SHIPPING_CHARGE;
    }

    @Override
    public String toString() {
        return "Clothing{" +
                super.toString() +
                ", size=" + size +
                ", material='" + material + '\'' +
                '}';
    }
}
