package Instagram.entity;

import Instagram.repository.impl.UserRepositoryImpl;
import Instagram.service.impl.UserServiceImpl;

import java.util.ArrayList;

public class Admin {

    UserServiceImpl userService=new UserServiceImpl();
    UserRepositoryImpl userRepository=new UserRepositoryImpl();
    //attributes
    private String userName;
    private String password;
    private String phoneNumber;
    private String email;
    private boolean state=true;

    //getter setter
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isStateFree() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }
    //constructor

    public Admin(String userName, String password, String phoneNumber, String email) {
        this.userName = userName;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    //behavior
    public void createSuggestion(User user){
       User u1= userService.signup("ujjawal","1234","1234567","ujjawal@gmail.com");
       User u2=userService.signup("sumit","1234","1234567","sumit@gmail.com");
       User u3=userService.signup("golu","1234","1234567","golu@gmail.com");
       User u4=userService.signup("manjeet","1234","1234567","manjeet@gmail.com");
       User u5= userService.signup("priyanka","1234","1234567","priyanka@gmail.com");
       User u6= userService.signup("utkarsh","1234","1234567","utkarsh@gmail.com");

        ArrayList<Suggestion> suggestion=new ArrayList<>();

        Suggestion s1=new Suggestion(u1.getUserName(),u1.getProfilePhotoUrl());
        Suggestion s2=new Suggestion(u2.getUserName(),u2.getProfilePhotoUrl());
        Suggestion s3=new Suggestion(u3.getUserName(),u3.getProfilePhotoUrl());
        Suggestion s4=new Suggestion(u4.getUserName(),u4.getProfilePhotoUrl());
        Suggestion s5=new Suggestion(u5.getUserName(),u5.getProfilePhotoUrl());
        Suggestion s6=new Suggestion(u6.getUserName(),u6.getProfilePhotoUrl());

        user.suggestions.add(s1);
        user.suggestions.add(s2);
        user.suggestions.add(s3);
        user.suggestions.add(s4);
        user.suggestions.add(s5);
        user.suggestions.add(s6);
    }
}
