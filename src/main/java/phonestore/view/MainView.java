package phonestore.view;

import phonestore.utils.ConsoleUtils;

public class MainView {
    private AdminView adminView = new AdminView();

    public void showMenu() {
        while (true) {
            ConsoleUtils.printHeader("HE THONG QUAN LY CUA HANG DIEN THOAI");
            System.out.println("1. Dang nhap Admin");
            System.out.println("2. Thoat");
            ConsoleUtils.printSeparator();

            int choice = ConsoleUtils.readInt("Nhap lua chon: ");

            switch (choice) {
                case 1:
                    adminView.login();
                    break;
                case 2:
                    System.out.println("Cam on ban da su dung chuong trinh!");
                    return;
                default:
                    System.out.println("Lua chon khong hop le. Vui long nhap lai!");
            }
        }
    }
}