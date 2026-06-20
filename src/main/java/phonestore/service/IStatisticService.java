package phonestore.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public interface IStatisticService {
    BigDecimal getRevenueByDate(LocalDate date);
    BigDecimal getRevenueByMonth(int month, int year);
    BigDecimal getRevenueByYear(int year);
    Map<LocalDate, BigDecimal> getDailyRevenue();
    Map<String, BigDecimal> getMonthlyRevenue();
    Map<Integer, BigDecimal> getYearlyRevenue();
}