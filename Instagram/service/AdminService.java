package Instagram.service;

import Instagram.entity.Suggestion;

import java.util.ArrayList;

public interface AdminService {
    ArrayList<Suggestion> createSuggestion(String userName);
}
