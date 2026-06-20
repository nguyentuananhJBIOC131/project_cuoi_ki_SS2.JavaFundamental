package phonestore.service.impl;

import phonestore.dao.IAdminDAO;
import phonestore.dao.impl.AdminDAOImpl;
import phonestore.model.Admin;
import phonestore.service.IAdminService;

public class AdminServiceImpl implements IAdminService {
    private IAdminDAO adminDAO = new AdminDAOImpl();

    @Override
    public boolean login(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Ten dang nhap khong duoc de trong");
            return false;
        }
        if (password == null || password.trim().isEmpty()) {
            System.out.println("Mat khau khong duoc de trong");
            return false;
        }
        return adminDAO.authenticate(username, password);
    }

    @Override
    public boolean addAdmin(Admin admin) {
        if (admin == null) {
            System.out.println("Thong tin admin khong hop le");
            return false;
        }
        if (admin.getUsername() == null || admin.getUsername().trim().isEmpty()) {
            System.out.println("Ten dang nhap khong duoc de trong");
            return false;
        }
        if (admin.getPassword() == null || admin.getPassword().trim().isEmpty()) {
            System.out.println("Mat khau khong duoc de trong");
            return false;
        }
        return adminDAO.insert(admin);
    }

    @Override
    public boolean updateAdmin(Admin admin) {
        if (admin == null || admin.getId() <= 0) {
            System.out.println("ID admin khong hop le");
            return false;
        }
        return adminDAO.update(admin);
    }

    @Override
    public boolean deleteAdmin(int id) {
        if (id <= 0) {
            System.out.println("ID admin khong hop le");
            return false;
        }
        return adminDAO.delete(id);
    }

    @Override
    public Admin getAdminByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Ten dang nhap khong duoc de trong");
            return null;
        }
        return adminDAO.findByUsername(username);
    }
}