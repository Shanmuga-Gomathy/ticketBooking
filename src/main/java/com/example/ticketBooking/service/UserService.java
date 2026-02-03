package com.example.ticketBooking.service;
import com.example.ticketBooking.model.User;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Service
public class UserService {
    private List<User> userList = new ArrayList<>();

  public UserService() {
     userList.add(new User(1L, "Gomathy", "Gomathy@gmail.com", 21));
       userList.add(new User(2L, "Rithu", "Rithu@gmail.com", 25));
  }

    public List<User> getAllUsers() {
        return userList;
    }

    public User getUserById(Long id) {
        Predicate<User> userFilterById = u -> u.getId().equals(id);
        return userList.stream()
                .filter(userFilterById)
                .findFirst()
                .orElse(null);
    }

    public User createUser(User user) {
        long newId = userList.size() + 1;
        user.setId(newId);
        userList.add(user);
        return user;
    }

    public User updateUser(Long id, User updatedUser) {
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getId().equals(id)) {
                updatedUser.setId(id);
                userList.set(i, updatedUser);
                return updatedUser;
            }
        }
        return null;
    }
    public User patchUser(Long id, User user) {
        for (User u : userList) {
            if (u.getId().equals(id)) {

                if (user.getName() != null)
                    u.setName(user.getName());

                if (user.getEmail() != null)
                    u.setEmail(user.getEmail());

                if (user.getAge() != 0)
                    u.setAge(user.getAge());

                return u;
            }
        }
        return null;
    }


    public boolean deleteUser(Long id) {
        return userList.removeIf(user -> user.getId().equals(id));
    }


}
