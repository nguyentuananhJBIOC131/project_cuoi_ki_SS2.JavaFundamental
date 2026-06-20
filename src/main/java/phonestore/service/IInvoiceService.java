package phonestore.service;

import phonestore.model.Invoice;
import phonestore.model.InvoiceDetail;
import java.time.LocalDate;
import java.util.List;

public interface IInvoiceService {
    List<Invoice> getAllInvoices();
    Invoice getInvoiceById(int id);
    boolean createInvoice(Invoice invoice, List<InvoiceDetail> details);
    List<Invoice> searchByCustomerName(String customerName);
    List<Invoice> searchByDate(LocalDate date);
    List<Invoice> searchByMonth(int month, int year);
    List<Invoice> searchByYear(int year);
}