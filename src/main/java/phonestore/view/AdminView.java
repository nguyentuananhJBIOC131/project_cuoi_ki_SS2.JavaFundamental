package phonestore.view;

import phonestore.model.Admin;
import phonestore.service.IAdminService;
import phonestore.service.impl.AdminServiceImpl;
import phonestore.utils.ConsoleUtils;

public class AdminView {
    private IAdminService adminService = new AdminServiceImpl();
    private ProductView productView = new ProductView();
    private CustomerView customerView = new CustomerView();
    private InvoiceView invoiceView = new InvoiceView();
    private StatisticView statisticView = new StatisticView();

    public void login() {
        ConsoleUtils.printHeader("DANG NHAP QUAN TRI");
        String username = ConsoleUtils.readString("Tai khoan: ");
        String password = ConsoleUtils.readString("Mat khau: ");

        if (adminService.login(username, password)) {
            System.out.println("Dang nhap thanh cong!");
            ConsoleUtils.pause();
            showMainMenu();
        } else {
            System.out.println("Dang nhap that bai! Sai tai khoan hoac mat khau.");
            ConsoleUtils.pause();
        }
    }

    private void showMainMenu() {
        while (true) {
            ConsoleUtils.printHeader("PHAN CHINH");
            System.out.println("1. Quan ly san pham dien thoai");
            System.out.println("2. Quan ly khach hang");
            System.out.println("3. Quan ly hoa don");
            System.out.println("4. Thong ke doanh thu");
            System.out.println("5. Dang xuat");
            ConsoleUtils.printSeparator();

            int choice = ConsoleUtils.readInt("Nhap lua chon: ");

            switch (choice) {
                case 1:
                    productView.showMenu();
                    break;
                case 2:
                    customerView.showMenu();
                    break;
                case 3:
                    invoiceView.showMenu();
                    break;
                case 4:
                    statisticView.showMenu();
                    break;
                case 5:
                    System.out.println("Dang xuat thanh cong!");
                    return;
                default:
                    System.out.println("Lua chon khong hop le. Vui long nhap lai!");
            }
        }
    }
}