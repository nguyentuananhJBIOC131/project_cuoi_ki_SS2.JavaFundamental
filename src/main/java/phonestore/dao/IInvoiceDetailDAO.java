package phonestore.dao;

import phonestore.model.InvoiceDetail;
import java.util.List;

public interface IInvoiceDetailDAO {
    List<InvoiceDetail> findByInvoiceId(int invoiceId);
    boolean insert(InvoiceDetail detail);
    boolean deleteByInvoiceId(int invoiceId);
}