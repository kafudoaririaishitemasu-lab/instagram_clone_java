package Instagram.controller;

import Instagram.entity.Suggestion;
import Instagram.entity.User;
import Instagram.service.impl.UserServiceImpl;

import java.util.ArrayList;

public class InstagramController {
    UserServiceImpl userService =new UserServiceImpl();
    Admins

    public User signup(String userName, String password, String phoneNumber, String email){

        return userService.signup(userName,password,phoneNumber,email);

    }

    public boolean signin(String userName, String password){
        return userService.signin(userName,password);
    }

    public void updateBio(String userName,String bio){
        userService.updateBio(userName,bio);
    }
    public void showBio(String userName){
        userService.showBio(userName);
    }

    public ArrayList<Suggestion> getSuggestion(String userName){
        return userService.getSuggestion(userName);
    }

    public ArrayList<Suggestion> createSuggestion(String userName){

    }
}
