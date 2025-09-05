package com.labs.ada.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.labs.ada.models.User;
import com.labs.ada.repository.UserMongoRepository;

@Service
public class UserMongoService implements UserService {

    private final UserMongoRepository userMongoRepository;

    @Autowired
    public UserMongoService(UserMongoRepository userMongoRepository) {
        this.userMongoRepository = userMongoRepository;
    }

    @Override
    public User save(User user) {
        return userMongoRepository.save(user);
    }

    @Override
    public Optional<User> findById(String id) {
        return userMongoRepository.findById(id);
    }

    @Override
    public List<User> all() {
        return userMongoRepository.findAll();
    }

    @Override
    public void deleteById(String id) {
        userMongoRepository.deleteById(id);
    }

    @Override
    public User update(User user, String userId) {
        if (user.getId() == null) {
            // Set the ID if it's not present (for updating existing user)
            Optional<User> existingUser = userMongoRepository.findById(userId);
            if (existingUser.isPresent()) {
                User userToUpdate = existingUser.get();
                userToUpdate.setName(user.getName());
                userToUpdate.setLastName(user.getLastName());
                userToUpdate.setEmail(user.getEmail());
                return userMongoRepository.save(userToUpdate);
            }
        }
        return userMongoRepository.save(user);
    }
}
