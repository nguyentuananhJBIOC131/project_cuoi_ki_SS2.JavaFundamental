package phonestore.service.impl;

import phonestore.dao.IInvoiceDAO;
import phonestore.dao.IInvoiceDetailDAO;
import phonestore.dao.IProductDAO;
import phonestore.dao.ICustomerDAO;
import phonestore.dao.impl.InvoiceDAOImpl;
import phonestore.dao.impl.InvoiceDetailDAOImpl;
import phonestore.dao.impl.ProductDAOImpl;
import phonestore.dao.impl.CustomerDAOImpl;
import phonestore.model.Invoice;
import phonestore.model.InvoiceDetail;
import phonestore.model.Product;
import phonestore.model.Customer;
import phonestore.service.IInvoiceService;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import phonestore.utils.DBUtil;

public class InvoiceServiceImpl implements IInvoiceService {
    private IInvoiceDAO invoiceDAO = new InvoiceDAOImpl();
    private IInvoiceDetailDAO invoiceDetailDAO = new InvoiceDetailDAOImpl();
    private IProductDAO productDAO = new ProductDAOImpl();
    private ICustomerDAO customerDAO = new CustomerDAOImpl();

    @Override
    public List<Invoice> getAllInvoices() {
        List<Invoice> invoices = invoiceDAO.findAll();
        // Load thong tin khach hang cho moi hoa don
        for (Invoice invoice : invoices) {
            Customer customer = customerDAO.findById(invoice.getCustomerId());
            invoice.setCustomer(customer);

            // Load chi tiet hoa don
            List<InvoiceDetail> details = invoiceDetailDAO.findByInvoiceId(invoice.getId());
            for (InvoiceDetail detail : details) {
                Product product = productDAO.findById(detail.getProductId());
                detail.setProduct(product);
            }
            invoice.setDetails(details);
        }
        if (invoices.isEmpty()) {
            System.out.println("Chua co hoa don nao trong he thong");
        }
        return invoices;
    }

    @Override
    public Invoice getInvoiceById(int id) {
        if (id <= 0) {
            System.out.println("ID hoa don khong hop le");
            return null;
        }
        Invoice invoice = invoiceDAO.findById(id);
        if (invoice == null) {
            System.out.println("Khong tim thay hoa don voi ID: " + id);
            return null;
        }

        // Load thong tin khach hang
        Customer customer = customerDAO.findById(invoice.getCustomerId());
        invoice.setCustomer(customer);

        // Load chi tiet hoa don
        List<InvoiceDetail> details = invoiceDetailDAO.findByInvoiceId(invoice.getId());
        for (InvoiceDetail detail : details) {
            Product product = productDAO.findById(detail.getProductId());
            detail.setProduct(product);
        }
        invoice.setDetails(details);

        return invoice;
    }

    @Override
    public boolean createInvoice(Invoice invoice, List<InvoiceDetail> details) {
        if (invoice == null) {
            System.out.println("Thong tin hoa don khong hop le");
            return false;
        }
        if (invoice.getCustomerId() <= 0) {
            System.out.println("ID khach hang khong hop le");
            return false;
        }
        if (details == null || details.isEmpty()) {
            System.out.println("Hoa don phai co it nhat 1 san pham");
            return false;
        }

        // Kiem tra khach hang ton tai
        if (!customerDAO.existsById(invoice.getCustomerId())) {
            System.out.println("Khach hang khong ton tai");
            return false;
        }

        Connection conn = null;
        try {
            conn = DBUtil.getConnection();
            conn.setAutoCommit(false);

            // Tinh tong tien
            BigDecimal total = BigDecimal.ZERO;
            for (InvoiceDetail detail : details) {
                Product product = productDAO.findById(detail.getProductId());
                if (product == null) {
                    System.out.println("San pham ID " + detail.getProductId() + " khong ton tai");
                    conn.rollback();
                    return false;
                }
                if (product.getStock() < detail.getQuantity()) {
                    System.out.println("Khong du ton kho cho san pham: " + product.getName());
                    conn.rollback();
                    return false;
                }
                detail.setUnitPrice(product.getPrice());
                total = total.add(product.getPrice().multiply(BigDecimal.valueOf(detail.getQuantity())));
            }

            invoice.setTotalAmount(total);

            // Luu hoa don
            boolean invoiceSaved = invoiceDAO.insert(invoice);
            if (!invoiceSaved) {
                conn.rollback();
                return false;
            }

            // Luu chi tiet hoa don
            int invoiceId = invoice.getId();
            for (InvoiceDetail detail : details) {
                detail.setInvoiceId(invoiceId);
                boolean detailSaved = invoiceDetailDAO.insert(detail);
                if (!detailSaved) {
                    conn.rollback();
                    return false;
                }
                // Cap nhat ton kho
                productDAO.updateStock(detail.getProductId(), detail.getQuantity());
            }

            conn.commit();
            System.out.println("Tao hoa don thanh cong! Ma hoa don: " + invoiceId);
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            return false;
        } finally {
            DBUtil.closeConnection(conn);
        }
    }

    @Override
    public List<Invoice> searchByCustomerName(String customerName) {
        if (customerName == null || customerName.trim().isEmpty()) {
            System.out.println("Ten khach hang khong duoc de trong");
            return null;
        }
        List<Invoice> invoices = invoiceDAO.findByCustomerName(customerName);
        for (Invoice invoice : invoices) {
            Customer customer = customerDAO.findById(invoice.getCustomerId());
            invoice.setCustomer(customer);
        }
        if (invoices.isEmpty()) {
            System.out.println("Khong tim thay hoa don cua khach hang: " + customerName);
        }
        return invoices;
    }

    @Override
    public List<Invoice> searchByDate(LocalDate date) {
        if (date == null) {
            System.out.println("Ngay khong hop le");
            return null;
        }
        List<Invoice> invoices = invoiceDAO.findByDate(date);
        for (Invoice invoice : invoices) {
            Customer customer = customerDAO.findById(invoice.getCustomerId());
            invoice.setCustomer(customer);
        }
        if (invoices.isEmpty()) {
            System.out.println("Khong tim thay hoa don trong ngay: " + date);
        }
        return invoices;
    }

    @Override
    public List<Invoice> searchByMonth(int month, int year) {
        if (month < 1 || month > 12) {
            System.out.println("Thang khong hop le (1-12)");
            return null;
        }
        if (year < 2000) {
            System.out.println("Nam khong hop le");
            return null;
        }
        List<Invoice> invoices = invoiceDAO.findByMonth(month, year);
        for (Invoice invoice : invoices) {
            Customer customer = customerDAO.findById(invoice.getCustomerId());
            invoice.setCustomer(customer);
        }
        if (invoices.isEmpty()) {
            System.out.println("Khong tim thay hoa don trong thang " + month + "/" + year);
        }
        return invoices;
    }

    @Override
    public List<Invoice> searchByYear(int year) {
        if (year < 2000) {
            System.out.println("Nam khong hop le");
            return null;
        }
        List<Invoice> invoices = invoiceDAO.findByYear(year);
        for (Invoice invoice : invoices) {
            Customer customer = customerDAO.findById(invoice.getCustomerId());
            invoice.setCustomer(customer);
        }
        if (invoices.isEmpty()) {
            System.out.println("Khong tim thay hoa don trong nam " + year);
        }
        return invoices;
    }
}