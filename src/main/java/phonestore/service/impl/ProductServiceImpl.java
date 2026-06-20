package phonestore.service.impl;

import phonestore.dao.IProductDAO;
import phonestore.dao.impl.ProductDAOImpl;
import phonestore.model.Product;
import phonestore.service.IProductService;

import java.math.BigDecimal;
import java.util.List;

public class ProductServiceImpl implements IProductService {
    private IProductDAO productDAO = new ProductDAOImpl();

    @Override
    public List<Product> getAllProducts() {
        List<Product> products = productDAO.findAll();
        if (products.isEmpty()) {
            System.out.println("Chua co san pham nao trong he thong");
        }
        return products;
    }

    @Override
    public Product getProductById(int id) {
        if (id <= 0) {
            System.out.println("ID san pham khong hop le");
            return null;
        }
        Product product = productDAO.findById(id);
        if (product == null) {
            System.out.println("Khong tim thay san pham voi ID: " + id);
        }
        return product;
    }

    @Override
    public boolean addProduct(Product product) {
        if (product == null) {
            System.out.println("Thong tin san pham khong hop le");
            return false;
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            System.out.println("Ten san pham khong duoc de trong");
            return false;
        }
        if (product.getBrand() == null || product.getBrand().trim().isEmpty()) {
            System.out.println("Thuong hieu khong duoc de trong");
            return false;
        }
        if (product.getPrice() == null || product.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Gia san pham phai lon hon 0");
            return false;
        }
        if (product.getStock() < 0) {
            System.out.println("So luong ton kho khong duoc am");
            return false;
        }
        return productDAO.insert(product);
    }

    @Override
    public boolean updateProduct(Product product) {
        if (product == null || product.getId() <= 0) {
            System.out.println("ID san pham khong hop le");
            return false;
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            System.out.println("Ten san pham khong duoc de trong");
            return false;
        }
        if (product.getBrand() == null || product.getBrand().trim().isEmpty()) {
            System.out.println("Thuong hieu khong duoc de trong");
            return false;
        }
        if (product.getPrice() == null || product.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Gia san pham phai lon hon 0");
            return false;
        }
        if (product.getStock() < 0) {
            System.out.println("So luong ton kho khong duoc am");
            return false;
        }
        return productDAO.update(product);
    }

    @Override
    public boolean deleteProduct(int id) {
        if (id <= 0) {
            System.out.println("ID san pham khong hop le");
            return false;
        }
        Product product = productDAO.findById(id);
        if (product == null) {
            System.out.println("Khong tim thay san pham voi ID: " + id);
            return false;
        }
        return productDAO.delete(id);
    }

    @Override
    public List<Product> searchByBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            System.out.println("Thuong hieu tim kiem khong duoc de trong");
            return null;
        }
        List<Product> products = productDAO.findByBrand(brand);
        if (products.isEmpty()) {
            System.out.println("Khong tim thay san pham thuoc thuong hieu: " + brand);
        }
        return products;
    }

    @Override
    public List<Product> searchByPriceRange(BigDecimal min, BigDecimal max) {
        if (min == null || max == null) {
            System.out.println("Khoang gia khong hop le");
            return null;
        }
        if (min.compareTo(max) > 0) {
            System.out.println("Gia toi thieu khong duoc lon hon gia toi da");
            return null;
        }
        List<Product> products = productDAO.findByPriceRange(min, max);
        if (products.isEmpty()) {
            System.out.println("Khong tim thay san pham trong khoang gia: " + min + " - " + max);
        }
        return products;
    }

    @Override
    public List<Product> searchByNameAndStock(String name, int minStock) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Ten san pham khong duoc de trong");
            return null;
        }
        if (minStock < 0) {
            System.out.println("So luong ton kho khong hop le");
            return null;
        }
        List<Product> products = productDAO.findByNameAndStock(name, minStock);
        if (products.isEmpty()) {
            System.out.println("Khong tim thay san pham phu hop");
        }
        return products;
    }

    @Override
    public boolean updateStock(int productId, int quantity) {
        if (productId <= 0) {
            System.out.println("ID san pham khong hop le");
            return false;
        }
        if (quantity <= 0) {
            System.out.println("So luong phai lon hon 0");
            return false;
        }
        Product product = productDAO.findById(productId);
        if (product == null) {
            System.out.println("Khong tim thay san pham");
            return false;
        }
        if (product.getStock() < quantity) {
            System.out.println("Khong du ton kho. Hien co: " + product.getStock());
            return false;
        }
        return productDAO.updateStock(productId, quantity);
    }
}