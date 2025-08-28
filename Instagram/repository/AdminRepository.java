package Instagram.repository;

import Instagram.entity.Admin;

import java.util.ArrayList;

public interface AdminRepository {
    ArrayList<Admin>  adminList= new ArrayList<>();

    public Admin save(Admin admin);
    public Admin getAFreeAdmin();
}
