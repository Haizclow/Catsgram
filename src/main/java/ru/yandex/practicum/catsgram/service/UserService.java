package ru.yandex.practicum.catsgram.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.catsgram.exception.ConditionsNotMetException;
import ru.yandex.practicum.catsgram.exception.DuplicatedDataException;
import ru.yandex.practicum.catsgram.exception.NotFoundException;
import ru.yandex.practicum.catsgram.model.User;

import java.time.Instant;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    private final Map <Long, User> users = new HashMap<>();

    public Collection<User> findAll () {
        return users.values();
    }

    public User create (User user) {
        if (user.getEmail() == null || user.getEmail().isBlank()){
            throw new ConditionsNotMetException("Имейл должен быть указан");
        }


        String email = user.getEmail().trim();
        if (isEmailAlreadyUsed(email)) {
            throw new DuplicatedDataException("Этот имейл уже используется");
        }

        user.setId(getNextId());
        user.setRegistrationDate(Instant.now());

        users.put(user.getId(), user);
        return user;
    }

    public User update(User newUser) {
        if (newUser.getId() == null) {
            throw new ConditionsNotMetException("Id должен быть указан");
        }

        User existingUser = users.get(newUser.getId());
        if (existingUser == null) {
            throw new NotFoundException("Пользователь с id " + newUser.getId() + " не найден");
        }

        if (newUser.getEmail() != null && !newUser.getEmail().equals(existingUser.getEmail())) {
            String email = newUser.getEmail().trim();
            if (isEmailAlreadyUsed(email)) {
                throw new DuplicatedDataException("Этот имейл уже используется");
            }
            existingUser.setEmail(email);
        }

        if (newUser.getUsername() != null) {
            existingUser.setUsername(newUser.getUsername());
        }

        if (newUser.getPassword() != null) {
            existingUser.setPassword(newUser.getPassword());
        }

        return existingUser;


    }

    private long getNextId() {
        long currentMaxId = users.keySet()
                .stream()
                .mapToLong(id -> id)
                .max()
                .orElse(0);
        return ++currentMaxId;
    }


    private boolean isEmailAlreadyUsed(String email) {
        if (email == null) return false;

        String cleanEmail = email.trim().toLowerCase();
        return users.values().stream()
                .anyMatch(user ->
                        user.getEmail() != null &&
                                user.getEmail().toLowerCase().equals(cleanEmail));
    }

    Optional<User> findUserById(Long id) {
        return Optional.ofNullable(users.get(id));
    }
}
