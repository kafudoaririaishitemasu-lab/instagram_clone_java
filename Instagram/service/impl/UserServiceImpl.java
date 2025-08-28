package Instagram.service.impl;

import Instagram.entity.Admin;
import Instagram.entity.Suggestion;
import Instagram.entity.User;
import Instagram.repository.impl.AdminRepositoryImpl;
import Instagram.repository.impl.UserRepositoryImpl;

import java.util.ArrayList;

public class UserServiceImpl {
    UserRepositoryImpl userRepo =new UserRepositoryImpl();
    AdminRepositoryImpl adminRepo = new AdminRepositoryImpl();

    public User signup(String userName , String password, String phoneNumber, String email){
        User user=new User(userName,password,phoneNumber,email);
        userRepo.save(user);
        return user;
    }

    public  boolean signin(String userName,String password){
        User user= userRepo.signin(userName,password);
        if(user==null) {
            System.out.println("naikhe bhail! feru se try kara.");
            return false;
        }
        else{
            System.out.println("ho gail");
            return true;
        }

    }

    public void updateBio(String userName,String bio){
        User user= userRepo.findByUserName(userName);
        if(user!=null){
//            UserRepo.setBio(userName,bio);
            user.setBio(bio);
        }
    }

    public void showBio(String userName){
        User user= userRepo.findByUserName(userName);
        System.out.println(user.getBio());
    }

    public ArrayList<Suggestion> getSuggestion(String userName){
        User user= userRepo.findByUserName(userName);
        if(user.getSuggestions()==null){
            Admin admin= adminRepo.getAFreeAdmin();
            admin.createSuggestion(user);
            admin.setState(true);
        }
        return user.getSuggestions();
    }
}

