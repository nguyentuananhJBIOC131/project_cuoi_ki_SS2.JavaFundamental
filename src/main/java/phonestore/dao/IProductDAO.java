package phonestore.dao;

import phonestore.model.Product;
import java.math.BigDecimal;
import java.util.List;

public interface IProductDAO {
    List<Product> findAll();
    Product findById(int id);
    List<Product> findByName(String name);
    List<Product> findByBrand(String brand);
    List<Product> findByPriceRange(BigDecimal min, BigDecimal max);
    List<Product> findByNameAndStock(String nameKeyword, int minStock);
    boolean insert(Product product);
    boolean update(Product product);
    boolean delete(int id);
    boolean updateStock(int productId, int quantity);
}