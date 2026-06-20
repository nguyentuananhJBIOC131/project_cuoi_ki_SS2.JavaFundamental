package phonestore.view;

import phonestore.model.Customer;
import phonestore.service.ICustomerService;
import phonestore.service.impl.CustomerServiceImpl;
import phonestore.utils.ConsoleUtils;

import java.util.List;

public class CustomerView {
    private ICustomerService customerService = new CustomerServiceImpl();

    public void showMenu() {
        while (true) {
            ConsoleUtils.printHeader("QUAN LY KHACH HANG");
            System.out.println("1. Hien thi danh sach khach hang");
            System.out.println("2. Them khach hang moi");
            System.out.println("3. Cap nhat thong tin khach hang");
            System.out.println("4. Xoa khach hang theo ID");
            System.out.println("5. Quay lai menu chinh");
            ConsoleUtils.printSeparator();

            int choice = ConsoleUtils.readInt("Nhap lua chon: ");

            switch (choice) {
                case 1:
                    showAllCustomers();
                    break;
                case 2:
                    addCustomer();
                    break;
                case 3:
                    updateCustomer();
                    break;
                case 4:
                    deleteCustomer();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Lua chon khong hop le. Vui long nhap lai!");
            }
            ConsoleUtils.pause();
        }
    }

    private void showAllCustomers() {
        ConsoleUtils.printHeader("DANH SACH KHACH HANG");
        List<Customer> customers = customerService.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("Chua co khach hang nao!");
            return;
        }
        System.out.println("ID | Ten | So dien thoai | Email | Dia chi");
        ConsoleUtils.printSeparator();
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    private void addCustomer() {
        ConsoleUtils.printHeader("THEM KHACH HANG MOI");
        String name = ConsoleUtils.readString("Ten khach hang: ");
        String phone = ConsoleUtils.readString("So dien thoai: ");
        String email = ConsoleUtils.readString("Email: ");
        String address = ConsoleUtils.readString("Dia chi: ");

        Customer customer = new Customer(name, phone, email, address);
        if (customerService.addCustomer(customer)) {
            System.out.println("Them khach hang thanh cong!");
        }
    }

    private void updateCustomer() {
        ConsoleUtils.printHeader("CAP NHAT KHACH HANG");
        int id = ConsoleUtils.readInt("Nhap ID khach hang can cap nhat: ");
        Customer customer = customerService.getCustomerById(id);
        if (customer == null) {
            return;
        }

        System.out.println("Thong tin hien tai: " + customer.getName());
        ConsoleUtils.printSeparator();

        String name = ConsoleUtils.readString("Ten khach hang moi (de trong neu khong doi): ");
        if (!name.isEmpty()) {
            customer.setName(name);
        }

        String phone = ConsoleUtils.readString("So dien thoai moi (de trong neu khong doi): ");
        if (!phone.isEmpty()) {
            customer.setPhone(phone);
        }

        String email = ConsoleUtils.readString("Email moi (de trong neu khong doi): ");
        if (!email.isEmpty()) {
            customer.setEmail(email);
        }

        String address = ConsoleUtils.readString("Dia chi moi (de trong neu khong doi): ");
        if (!address.isEmpty()) {
            customer.setAddress(address);
        }

        if (customerService.updateCustomer(customer)) {
            System.out.println("Cap nhat khach hang thanh cong!");
        }
    }

    private void deleteCustomer() {
        ConsoleUtils.printHeader("XOA KHACH HANG");
        int id = ConsoleUtils.readInt("Nhap ID khach hang can xoa: ");
        Customer customer = customerService.getCustomerById(id);
        if (customer == null) {
            return;
        }

        System.out.println("Ban co muon xoa khach hang: " + customer.getName() + "?");
        if (ConsoleUtils.confirm("Xac nhan")) {
            if (customerService.deleteCustomer(id)) {
                System.out.println("Xoa khach hang thanh cong!");
            }
        } else {
            System.out.println("Huy xoa khach hang!");
        }
    }
}