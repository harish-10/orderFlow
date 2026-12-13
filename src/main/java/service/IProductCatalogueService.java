package service;

import model.Product;
import java.math.BigDecimal;

public interface IProductCatalogueService {

    void addProduct(Product product);

    Product findById(Long id);

    Product findByName(String name);

    void displayAllProducts();

    BigDecimal calculateTotalInventoryValue();

    int countProducts();
}
