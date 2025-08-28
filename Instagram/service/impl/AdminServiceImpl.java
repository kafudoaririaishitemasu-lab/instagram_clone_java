package Instagram.service.impl;

import Instagram.entity.Admin;
import Instagram.entity.Suggestion;
import Instagram.entity.User;
import Instagram.repository.impl.AdminRepositoryImpl;
import Instagram.repository.impl.UserRepositoryImpl;
import Instagram.service.AdminService;

import java.util.ArrayList;

public class AdminServiceImpl implements AdminService {
    AdminRepositoryImpl adminRepo=new AdminRepositoryImpl();
    UserRepositoryImpl userRepo=new UserRepositoryImpl();
    @Override
    public ArrayList<Suggestion> createSuggestion(String userName) {
        Admin admin=adminRepo.getAFreeAdmin();
        User user=userRepo.findByUserName(userName);
        admin.createSuggestion(user);
        return user.getSuggestions();
    }
}
