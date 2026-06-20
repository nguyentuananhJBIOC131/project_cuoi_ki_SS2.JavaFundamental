package phonestore.view;

import phonestore.model.Product;
import phonestore.service.IProductService;
import phonestore.service.impl.ProductServiceImpl;
import phonestore.utils.ConsoleUtils;

import java.math.BigDecimal;
import java.util.List;

public class ProductView {
    private IProductService productService = new ProductServiceImpl();

    public void showMenu() {
        while (true) {
            ConsoleUtils.printHeader("QUAN LY SAN PHAM");
            System.out.println("1. Hien thi danh sach san pham");
            System.out.println("2. Them san pham moi");
            System.out.println("3. Cap nhat thong tin san pham");
            System.out.println("4. Xoa san pham theo ID");
            System.out.println("5. Tim kiem theo thuong hieu");
            System.out.println("6. Tim kiem theo khoang gia");
            System.out.println("7. Tim kiem theo ten va ton kho");
            System.out.println("8. Quay lai menu chinh");
            ConsoleUtils.printSeparator();

            int choice = ConsoleUtils.readInt("Nhap lua chon: ");

            switch (choice) {
                case 1:
                    showAllProducts();
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    searchByBrand();
                    break;
                case 6:
                    searchByPriceRange();
                    break;
                case 7:
                    searchByNameAndStock();
                    break;
                case 8:
                    return;
                default:
                    System.out.println("Lua chon khong hop le. Vui long nhap lai!");
            }
            ConsoleUtils.pause();
        }
    }

    private void showAllProducts() {
        ConsoleUtils.printHeader("DANH SACH SAN PHAM");
        List<Product> products = productService.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("Chua co san pham nao!");
            return;
        }
        System.out.println("ID | Ten san pham | Thuong hieu | Gia | Ton kho");
        ConsoleUtils.printSeparator();
        for (Product p : products) {
            System.out.println(p);
        }
    }

    private void addProduct() {
        ConsoleUtils.printHeader("THEM SAN PHAM MOI");
        String name = ConsoleUtils.readString("Ten san pham: ");
        String brand = ConsoleUtils.readString("Thuong hieu: ");
        BigDecimal price = ConsoleUtils.readBigDecimal("Gia: ");
        int stock = ConsoleUtils.readInt("So luong ton kho: ");

        Product product = new Product(name, brand, price, stock);
        if (productService.addProduct(product)) {
            System.out.println("Them san pham thanh cong!");
        }
    }

    private void updateProduct() {
        ConsoleUtils.printHeader("CAP NHAT SAN PHAM");
        int id = ConsoleUtils.readInt("Nhap ID san pham can cap nhat: ");
        Product product = productService.getProductById(id);
        if (product == null) {
            return;
        }

        System.out.println("Thong tin hien tai: " + product);
        ConsoleUtils.printSeparator();

        String name = ConsoleUtils.readString("Ten san pham moi (de trong neu khong doi): ");
        if (!name.isEmpty()) {
            product.setName(name);
        }

        String brand = ConsoleUtils.readString("Thuong hieu moi (de trong neu khong doi): ");
        if (!brand.isEmpty()) {
            product.setBrand(brand);
        }

        String priceInput = ConsoleUtils.readString("Gia moi (de trong neu khong doi): ");
        if (!priceInput.isEmpty()) {
            product.setPrice(new BigDecimal(priceInput));
        }

        String stockInput = ConsoleUtils.readString("Ton kho moi (de trong neu khong doi): ");
        if (!stockInput.isEmpty()) {
            product.setStock(Integer.parseInt(stockInput));
        }

        if (productService.updateProduct(product)) {
            System.out.println("Cap nhat san pham thanh cong!");
        }
    }

    private void deleteProduct() {
        ConsoleUtils.printHeader("XOA SAN PHAM");
        int id = ConsoleUtils.readInt("Nhap ID san pham can xoa: ");
        Product product = productService.getProductById(id);
        if (product == null) {
            return;
        }

        System.out.println("Ban co muon xoa san pham: " + product.getName() + "?");
        if (ConsoleUtils.confirm("Xac nhan")) {
            if (productService.deleteProduct(id)) {
                System.out.println("Xoa san pham thanh cong!");
            }
        } else {
            System.out.println("Huy xoa san pham!");
        }
    }

    private void searchByBrand() {
        ConsoleUtils.printHeader("TIM KIEM THEO THUONG HIEU");
        String brand = ConsoleUtils.readString("Nhap thuong hieu can tim: ");
        List<Product> products = productService.searchByBrand(brand);
        if (products == null || products.isEmpty()) {
            return;
        }
        System.out.println("Ket qua tim kiem:");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    private void searchByPriceRange() {
        ConsoleUtils.printHeader("TIM KIEM THEO KHOANG GIA");
        BigDecimal min = ConsoleUtils.readBigDecimal("Gia tu: ");
        BigDecimal max = ConsoleUtils.readBigDecimal("Gia den: ");
        List<Product> products = productService.searchByPriceRange(min, max);
        if (products == null || products.isEmpty()) {
            return;
        }
        System.out.println("Ket qua tim kiem:");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    private void searchByNameAndStock() {
        ConsoleUtils.printHeader("TIM KIEM THEO TEN VA TON KHO");
        String name = ConsoleUtils.readString("Nhap ten san pham: ");
        int minStock = ConsoleUtils.readInt("Ton kho toi thieu: ");
        List<Product> products = productService.searchByNameAndStock(name, minStock);
        if (products == null || products.isEmpty()) {
            return;
        }
        System.out.println("Ket qua tim kiem:");
        for (Product p : products) {
            System.out.println(p);
        }
    }
}