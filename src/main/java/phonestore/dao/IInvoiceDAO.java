package phonestore.dao;

import phonestore.model.Invoice;
import java.time.LocalDate;
import java.util.List;

public interface IInvoiceDAO {
    List<Invoice> findAll();
    Invoice findById(int id);
    List<Invoice> findByCustomerName(String customerName);
    List<Invoice> findByDate(LocalDate date);
    List<Invoice> findByMonth(int month, int year);
    List<Invoice> findByYear(int year);
    boolean insert(Invoice invoice);
    boolean delete(int id);
    int getLastInvoiceId();
}