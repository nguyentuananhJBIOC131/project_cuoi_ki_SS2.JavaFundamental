package phonestore;

import phonestore.view.MainView;

public class Main {
    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");

        System.out.println("     PHONESTORE MANAGEMENT");
        System.out.println("He thong quan ly cua hang dien thoai");
        System.out.println();

        MainView mainView = new MainView();
        mainView.showMenu();
    }
}