package phonestore.view;

import phonestore.model.Customer;
import phonestore.model.Invoice;
import phonestore.model.InvoiceDetail;
import phonestore.model.Product;
import phonestore.service.ICustomerService;
import phonestore.service.IInvoiceService;
import phonestore.service.IProductService;
import phonestore.service.impl.CustomerServiceImpl;
import phonestore.service.impl.InvoiceServiceImpl;
import phonestore.service.impl.ProductServiceImpl;
import phonestore.utils.ConsoleUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class InvoiceView {
    private IInvoiceService invoiceService = new InvoiceServiceImpl();
    private ICustomerService customerService = new CustomerServiceImpl();
    private IProductService productService = new ProductServiceImpl();

    public void showMenu() {
        while (true) {
            ConsoleUtils.printHeader("QUAN LY HOA DON");
            System.out.println("1. Hien thi danh sach hoa don");
            System.out.println("2. Them moi hoa don");
            System.out.println("3. Tim kiem hoa don");
            System.out.println("4. Quay lai menu chinh");
            ConsoleUtils.printSeparator();

            int choice = ConsoleUtils.readInt("Nhap lua chon: ");

            switch (choice) {
                case 1:
                    showAllInvoices();
                    break;
                case 2:
                    createInvoice();
                    break;
                case 3:
                    searchInvoiceMenu();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Lua chon khong hop le. Vui long nhap lai!");
            }
            ConsoleUtils.pause();
        }
    }

    private void showAllInvoices() {
        ConsoleUtils.printHeader("DANH SACH HOA DON");
        List<Invoice> invoices = invoiceService.getAllInvoices();
        if (invoices.isEmpty()) {
            System.out.println("Chua co hoa don nao!");
            return;
        }
        for (Invoice i : invoices) {
            System.out.println(i);
        }
    }

    private void createInvoice() {
        ConsoleUtils.printHeader("TAO HOA DON MOI");

        // Chon khach hang
        System.out.println("Danh sach khach hang:");
        List<Customer> customers = customerService.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("Chua co khach hang. Vui long them khach hang truoc!");
            return;
        }
        for (Customer c : customers) {
            System.out.println(c.getId() + ". " + c.getName());
        }

        int customerId = ConsoleUtils.readInt("Chon ID khach hang: ");
        Customer customer = customerService.getCustomerById(customerId);
        if (customer == null) {
            System.out.println("Khach hang khong ton tai!");
            return;
        }

        // Them san pham vao hoa don
        List<InvoiceDetail> details = new ArrayList<>();
        while (true) {
            ConsoleUtils.printSubHeader("THEM SAN PHAM");
            System.out.println("Danh sach san pham:");
            List<Product> products = productService.getAllProducts();
            if (products.isEmpty()) {
                System.out.println("Khong co san pham nao!");
                return;
            }
            for (Product p : products) {
                System.out.println(p);
            }

            int productId = ConsoleUtils.readInt("Nhap ID san pham (0 de ket thuc): ");
            if (productId == 0) break;

            Product product = productService.getProductById(productId);
            if (product == null) {
                System.out.println("San pham khong ton tai!");
                continue;
            }

            int quantity = ConsoleUtils.readInt("Nhap so luong: ");
            if (quantity <= 0) {
                System.out.println("So luong phai lon hon 0!");
                continue;
            }
            if (quantity > product.getStock()) {
                System.out.println("Khong du ton kho! Hien co: " + product.getStock());
                continue;
            }

            InvoiceDetail detail = new InvoiceDetail();
            detail.setProductId(productId);
            detail.setQuantity(quantity);
            detail.setUnitPrice(product.getPrice());
            detail.setProduct(product);
            details.add(detail);

            System.out.println("Da them san pham: " + product.getName() + " x " + quantity);
        }

        if (details.isEmpty()) {
            System.out.println("Hoa don phai co it nhat 1 san pham!");
            return;
        }

        // Tao hoa don
        Invoice invoice = new Invoice();
        invoice.setCustomerId(customerId);
        invoice.setCustomer(customer);

        if (invoiceService.createInvoice(invoice, details)) {
            System.out.println("Tao hoa don thanh cong!");
            System.out.println("Hoa don #" + invoice.getId());
            System.out.println("Khach hang: " + customer.getName());
            System.out.println("Tong tien: " + invoice.getTotalAmount());
        }
    }

    private void searchInvoiceMenu() {
        while (true) {
            ConsoleUtils.printHeader("TIM KIEM HOA DON");
            System.out.println("1. Tim theo ten khach hang");
            System.out.println("2. Tim theo ngay");
            System.out.println("3. Tim theo thang/nam");
            System.out.println("4. Tim theo nam");
            System.out.println("5. Quay lai");
            ConsoleUtils.printSeparator();

            int choice = ConsoleUtils.readInt("Nhap lua chon: ");

            switch (choice) {
                case 1:
                    searchByCustomerName();
                    break;
                case 2:
                    searchByDate();
                    break;
                case 3:
                    searchByMonth();
                    break;
                case 4:
                    searchByYear();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
            ConsoleUtils.pause();
        }
    }

    private void searchByCustomerName() {
        ConsoleUtils.printHeader("TIM THEO TEN KHACH HANG");
        String name = ConsoleUtils.readString("Nhap ten khach hang: ");
        List<Invoice> invoices = invoiceService.searchByCustomerName(name);
        if (invoices == null || invoices.isEmpty()) {
            return;
        }
        for (Invoice i : invoices) {
            System.out.println(i);
        }
    }

    private void searchByDate() {
        ConsoleUtils.printHeader("TIM THEO NGAY");
        String dateStr = ConsoleUtils.readString("Nhap ngay (dd/MM/yyyy): ");
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate date = LocalDate.parse(dateStr, formatter);
            List<Invoice> invoices = invoiceService.searchByDate(date);
            if (invoices == null || invoices.isEmpty()) {
                return;
            }
            for (Invoice i : invoices) {
                System.out.println(i);
            }
        } catch (Exception e) {
            System.out.println("Ngay khong hop le! Dinh dang dd/MM/yyyy");
        }
    }

    private void searchByMonth() {
        ConsoleUtils.printHeader("TIM THEO THANG/NAM");
        int month = ConsoleUtils.readInt("Nhap thang (1-12): ");
        int year = ConsoleUtils.readInt("Nhap nam: ");
        List<Invoice> invoices = invoiceService.searchByMonth(month, year);
        if (invoices == null || invoices.isEmpty()) {
            return;
        }
        for (Invoice i : invoices) {
            System.out.println(i);
        }
    }

    private void searchByYear() {
        ConsoleUtils.printHeader("TIM THEO NAM");
        int year = ConsoleUtils.readInt("Nhap nam: ");
        List<Invoice> invoices = invoiceService.searchByYear(year);
        if (invoices == null || invoices.isEmpty()) {
            return;
        }
        for (Invoice i : invoices) {
            System.out.println(i);
        }
    }
}