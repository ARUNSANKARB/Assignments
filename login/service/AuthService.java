package login.service;

import login.repository.UserRepository;
import login.entity.User;
public class AuthService {
    UserRepository userRepository = new UserRepository();

    public boolean processLogin(String username, String password) {
        User[] users = userRepository.getAllUsers();
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) return true;
        }
        return false;
    }
}
