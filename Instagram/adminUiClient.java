package Instagram;

import Instagram.controller.InstagramController;

public class adminUiClient {
    public static void main(String[] args) {
        InstagramController ig=new InstagramController();
        ig.createSuggestion("alok");
    }
}
