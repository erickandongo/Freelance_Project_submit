package org.example.freelance.Service;

import org.example.freelance.DAO.UserDAO;

public class AuthService {
    public static String login(String email, String password) {
        return UserDAO.authenticate(email, password);
    }
}
