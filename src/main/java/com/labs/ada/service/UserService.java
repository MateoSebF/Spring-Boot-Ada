package com.labs.ada.service;

import java.util.List;
import java.util.Optional;

import com.labs.ada.models.User;

public interface UserService {
    User save(User user);

    Optional<User> findById(String id);

    List<User> all();

    void deleteById(String id);

    User update(User user, String userId);
}
