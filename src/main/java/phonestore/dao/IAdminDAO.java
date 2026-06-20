package phonestore.dao;

import phonestore.model.Admin;

public interface IAdminDAO {
    Admin findByUsername(String username);
    boolean authenticate(String username, String password);
    boolean insert(Admin admin);
    boolean update(Admin admin);
    boolean delete(int id);
}