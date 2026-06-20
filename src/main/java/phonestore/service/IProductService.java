package phonestore.service;

import phonestore.model.Product;
import java.math.BigDecimal;
import java.util.List;

public interface IProductService {
    List<Product> getAllProducts();
    Product getProductById(int id);
    boolean addProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(int id);
    List<Product> searchByBrand(String brand);
    List<Product> searchByPriceRange(BigDecimal min, BigDecimal max);
    List<Product> searchByNameAndStock(String name, int minStock);
    boolean updateStock(int productId, int quantity);
}