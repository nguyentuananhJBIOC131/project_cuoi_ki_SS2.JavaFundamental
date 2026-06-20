package phonestore.dao;

import phonestore.model.Customer;
import java.util.List;

public interface ICustomerDAO {
    List<Customer> findAll();
    Customer findById(int id);
    Customer findByEmail(String email);
    Customer findByPhone(String phone);
    List<Customer> findByName(String name);
    boolean insert(Customer customer);
    boolean update(Customer customer);
    boolean delete(int id);
    boolean existsById(int id);
}