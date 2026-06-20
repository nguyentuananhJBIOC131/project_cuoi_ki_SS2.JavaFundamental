package phonestore.service;

import phonestore.model.Customer;
import java.util.List;

public interface ICustomerService {
    List<Customer> getAllCustomers();
    Customer getCustomerById(int id);
    boolean addCustomer(Customer customer);
    boolean updateCustomer(Customer customer);
    boolean deleteCustomer(int id);
    Customer findCustomerByEmail(String email);
    Customer findCustomerByPhone(String phone);
    List<Customer> searchCustomerByName(String name);
    boolean existsCustomer(int id);
}