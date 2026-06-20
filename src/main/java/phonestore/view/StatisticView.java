package phonestore.view;

import phonestore.service.IStatisticService;
import phonestore.service.impl.StatisticServiceImpl;
import phonestore.utils.ConsoleUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class StatisticView {
    private IStatisticService statisticService = new StatisticServiceImpl();

    public void showMenu() {
        while (true) {
            ConsoleUtils.printHeader("THONG KE DOANH THU");
            System.out.println("1. Doanh thu theo ngay");
            System.out.println("2. Doanh thu theo thang");
            System.out.println("3. Doanh thu theo nam");
            System.out.println("4. Quay lai menu chinh");
            ConsoleUtils.printSeparator();

            int choice = ConsoleUtils.readInt("Nhap lua chon: ");

            switch (choice) {
                case 1:
                    revenueByDate();
                    break;
                case 2:
                    revenueByMonth();
                    break;
                case 3:
                    revenueByYear();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Lua chon khong hop le. Vui long nhap lai!");
            }
            ConsoleUtils.pause();
        }
    }

    private void revenueByDate() {
        ConsoleUtils.printHeader("DOANH THU THEO NGAY");

        System.out.println("Doanh thu tung ngay:");
        Map<LocalDate, BigDecimal> dailyRevenue = statisticService.getDailyRevenue();
        if (dailyRevenue.isEmpty()) {
            System.out.println("Chua co du lieu doanh thu!");
            return;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<LocalDate, BigDecimal> entry : dailyRevenue.entrySet()) {
            System.out.println(entry.getKey().format(formatter) + ": " + entry.getValue());
            total = total.add(entry.getValue());
        }
        ConsoleUtils.printSeparator();
        System.out.println("Tong doanh thu: " + total);
    }

    private void revenueByMonth() {
        ConsoleUtils.printHeader("DOANH THU THEO THANG");

        System.out.println("Doanh thu tung thang:");
        Map<String, BigDecimal> monthlyRevenue = statisticService.getMonthlyRevenue();
        if (monthlyRevenue.isEmpty()) {
            System.out.println("Chua co du lieu doanh thu!");
            return;
        }
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<String, BigDecimal> entry : monthlyRevenue.entrySet()) {
            System.out.println("Thang " + entry.getKey() + ": " + entry.getValue());
            total = total.add(entry.getValue());
        }
        ConsoleUtils.printSeparator();
        System.out.println("Tong doanh thu: " + total);
    }

    private void revenueByYear() {
        ConsoleUtils.printHeader("DOANH THU THEO NAM");

        System.out.println("Doanh thu tung nam:");
        Map<Integer, BigDecimal> yearlyRevenue = statisticService.getYearlyRevenue();
        if (yearlyRevenue.isEmpty()) {
            System.out.println("Chua co du lieu doanh thu!");
            return;
        }
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<Integer, BigDecimal> entry : yearlyRevenue.entrySet()) {
            System.out.println("Nam " + entry.getKey() + ": " + entry.getValue());
            total = total.add(entry.getValue());
        }
        ConsoleUtils.printSeparator();
        System.out.println("Tong doanh thu: " + total);
    }
}