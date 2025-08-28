package Instagram.repository.impl;

import Instagram.entity.Admin;

import java.util.ArrayList;

public class AdminRepositoryImpl {
    ArrayList<Admin> adminList= new ArrayList<>();

    public Admin save(Admin admin){
        adminList.add(admin);
        return admin;
    }
    public Admin getAFreeAdmin(){
        for (Admin x : adminList){
            if(x.isStateFree()){
                x.setState(false);
                return x;
            }
        }
        return null;
    }
}
