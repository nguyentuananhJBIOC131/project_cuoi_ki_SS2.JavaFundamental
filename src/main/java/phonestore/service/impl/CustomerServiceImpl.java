package phonestore.service.impl;

import phonestore.dao.ICustomerDAO;
import phonestore.dao.impl.CustomerDAOImpl;
import phonestore.model.Customer;
import phonestore.service.ICustomerService;

import java.util.List;

public class CustomerServiceImpl implements ICustomerService {
    private ICustomerDAO customerDAO = new CustomerDAOImpl();

    @Override
    public List<Customer> getAllCustomers() {
        List<Customer> customers = customerDAO.findAll();
        if (customers.isEmpty()) {
            System.out.println("Chua co khach hang nao trong he thong");
        }
        return customers;
    }

    @Override
    public Customer getCustomerById(int id) {
        if (id <= 0) {
            System.out.println("ID khach hang khong hop le");
            return null;
        }
        Customer customer = customerDAO.findById(id);
        if (customer == null) {
            System.out.println("Khong tim thay khach hang voi ID: " + id);
        }
        return customer;
    }

    @Override
    public boolean addCustomer(Customer customer) {
        if (customer == null) {
            System.out.println("Thong tin khach hang khong hop le");
            return false;
        }
        if (customer.getName() == null || customer.getName().trim().isEmpty()) {
            System.out.println("Ten khach hang khong duoc de trong");
            return false;
        }

        // Kiem tra email da ton tai chua
        if (customer.getEmail() != null && !customer.getEmail().trim().isEmpty()) {
            Customer existing = customerDAO.findByEmail(customer.getEmail());
            if (existing != null) {
                System.out.println("Email da duoc su dung boi khach hang khac");
                return false;
            }
        }

        // Kiem tra so dien thoai da ton tai chua
        if (customer.getPhone() != null && !customer.getPhone().trim().isEmpty()) {
            Customer existing = customerDAO.findByPhone(customer.getPhone());
            if (existing != null) {
                System.out.println("So dien thoai da duoc su dung boi khach hang khac");
                return false;
            }
        }

        return customerDAO.insert(customer);
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        if (customer == null || customer.getId() <= 0) {
            System.out.println("ID khach hang khong hop le");
            return false;
        }
        if (customer.getName() == null || customer.getName().trim().isEmpty()) {
            System.out.println("Ten khach hang khong duoc de trong");
            return false;
        }

        // Kiem tra khach hang co ton tai khong
        if (!customerDAO.existsById(customer.getId())) {
            System.out.println("Khong tim thay khach hang voi ID: " + customer.getId());
            return false;
        }

        return customerDAO.update(customer);
    }

    @Override
    public boolean deleteCustomer(int id) {
        if (id <= 0) {
            System.out.println("ID khach hang khong hop le");
            return false;
        }
        if (!customerDAO.existsById(id)) {
            System.out.println("Khong tim thay khach hang voi ID: " + id);
            return false;
        }
        return customerDAO.delete(id);
    }

    @Override
    public Customer findCustomerByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.out.println("Email khong duoc de trong");
            return null;
        }
        Customer customer = customerDAO.findByEmail(email);
        if (customer == null) {
            System.out.println("Khong tim thay khach hang voi email: " + email);
        }
        return customer;
    }

    @Override
    public Customer findCustomerByPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            System.out.println("So dien thoai khong duoc de trong");
            return null;
        }
        Customer customer = customerDAO.findByPhone(phone);
        if (customer == null) {
            System.out.println("Khong tim thay khach hang voi so dien thoai: " + phone);
        }
        return customer;
    }

    @Override
    public List<Customer> searchCustomerByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Ten khach hang khong duoc de trong");
            return null;
        }
        List<Customer> customers = customerDAO.findByName(name);
        if (customers.isEmpty()) {
            System.out.println("Khong tim thay khach hang voi ten: " + name);
        }
        return customers;
    }

    @Override
    public boolean existsCustomer(int id) {
        if (id <= 0) {
            return false;
        }
        return customerDAO.existsById(id);
    }
}