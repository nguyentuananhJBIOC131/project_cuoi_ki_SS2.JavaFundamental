package phonestore.service.impl;

import phonestore.dao.IInvoiceDAO;
import phonestore.dao.impl.InvoiceDAOImpl;
import phonestore.model.Invoice;
import phonestore.service.IStatisticService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class StatisticServiceImpl implements IStatisticService {
    private IInvoiceDAO invoiceDAO = new InvoiceDAOImpl();

    @Override
    public BigDecimal getRevenueByDate(LocalDate date) {
        if (date == null) {
            System.out.println("Ngay khong hop le");
            return BigDecimal.ZERO;
        }
        List<Invoice> invoices = invoiceDAO.findByDate(date);
        BigDecimal total = BigDecimal.ZERO;
        for (Invoice invoice : invoices) {
            total = total.add(invoice.getTotalAmount());
        }
        return total;
    }

    @Override
    public BigDecimal getRevenueByMonth(int month, int year) {
        if (month < 1 || month > 12) {
            System.out.println("Thang khong hop le (1-12)");
            return BigDecimal.ZERO;
        }
        if (year < 2000) {
            System.out.println("Nam khong hop le");
            return BigDecimal.ZERO;
        }
        List<Invoice> invoices = invoiceDAO.findByMonth(month, year);
        BigDecimal total = BigDecimal.ZERO;
        for (Invoice invoice : invoices) {
            total = total.add(invoice.getTotalAmount());
        }
        return total;
    }

    @Override
    public BigDecimal getRevenueByYear(int year) {
        if (year < 2000) {
            System.out.println("Nam khong hop le");
            return BigDecimal.ZERO;
        }
        List<Invoice> invoices = invoiceDAO.findByYear(year);
        BigDecimal total = BigDecimal.ZERO;
        for (Invoice invoice : invoices) {
            total = total.add(invoice.getTotalAmount());
        }
        return total;
    }

    @Override
    public Map<LocalDate, BigDecimal> getDailyRevenue() {
        List<Invoice> invoices = invoiceDAO.findAll();
        Map<LocalDate, BigDecimal> dailyRevenue = new TreeMap<>();

        for (Invoice invoice : invoices) {
            LocalDate date = invoice.getCreatedAt().toLocalDate();
            dailyRevenue.put(date, dailyRevenue.getOrDefault(date, BigDecimal.ZERO)
                    .add(invoice.getTotalAmount()));
        }
        return dailyRevenue;
    }

    @Override
    public Map<String, BigDecimal> getMonthlyRevenue() {
        List<Invoice> invoices = invoiceDAO.findAll();
        Map<String, BigDecimal> monthlyRevenue = new TreeMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");

        for (Invoice invoice : invoices) {
            String month = invoice.getCreatedAt().format(formatter);
            monthlyRevenue.put(month, monthlyRevenue.getOrDefault(month, BigDecimal.ZERO)
                    .add(invoice.getTotalAmount()));
        }
        return monthlyRevenue;
    }

    @Override
    public Map<Integer, BigDecimal> getYearlyRevenue() {
        List<Invoice> invoices = invoiceDAO.findAll();
        Map<Integer, BigDecimal> yearlyRevenue = new TreeMap<>();

        for (Invoice invoice : invoices) {
            int year = invoice.getCreatedAt().getYear();
            yearlyRevenue.put(year, yearlyRevenue.getOrDefault(year, BigDecimal.ZERO)
                    .add(invoice.getTotalAmount()));
        }
        return yearlyRevenue;
    }
}