package com.example.ticketBooking.service;

import com.example.ticketBooking.model.User;
import com.example.ticketBooking.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User createUser(User user) {
        user.setId(null);
        return userRepository.save(user);
    }

    public User updateUser(Long id, User user) {
        if (!userRepository.existsById(id)) {
            return null;
        }
        user.setId(id);
        return userRepository.save(user);
    }
    public User patchUser(Long id, User user) {
        return userRepository.findById(id).map(existingUser -> {

            if (user.getName() != null)
                existingUser.setName(user.getName());

            if (user.getEmail() != null)
                existingUser.setEmail(user.getEmail());

            if (user.getAge() != 0)
                existingUser.setAge(user.getAge());

            return userRepository.save(existingUser);
        }).orElse(null);
    }

    public boolean deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }

}
