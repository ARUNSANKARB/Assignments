package login.repository;

import login.enums.Role;
import login.entity.User;

public class UserRepository {
    public User[] getAllUsers(){
        User u1 = new User("bas",1, "harry@123", Role.LEARNER, true);
        User u2 = new User("arun",2, "ronald@123", Role.LEARNER, false);
        User u3 = new User("sankar",3, "albus@123", Role.INSTRUCTOR, true);
        User[] userArray = new User[]{u1,u2,u3};
        return userArray;
    }

}
