package Instagram.entity;

public class Suggestion {
    private String userName;
    private String profilePhotoUrl;

    //constructor
    public Suggestion(String userName , String profilePhotoUrl) {
        this.userName = userName;
        this.profilePhotoUrl = profilePhotoUrl;
    }

    //getter setter

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getProfilePhotoUrl() {
        return profilePhotoUrl;
    }

    public void setProfilePhotoUrl(String profilePhotoUrl) {
        this.profilePhotoUrl = profilePhotoUrl;
    }
}
