package phonestore.service;

import phonestore.model.Admin;

public interface IAdminService {
    boolean login(String username, String password);
    boolean addAdmin(Admin admin);
    boolean updateAdmin(Admin admin);
    boolean deleteAdmin(int id);
    Admin getAdminByUsername(String username);
}