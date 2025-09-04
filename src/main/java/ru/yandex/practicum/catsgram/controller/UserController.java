//package ru.yandex.practicum.catsgram.controller;
//
//import org.springframework.web.bind.annotation.*;
//import ru.yandex.practicum.catsgram.exception.ConditionsNotMetException;
//import ru.yandex.practicum.catsgram.exception.DuplicatedDataException;
//import ru.yandex.practicum.catsgram.exception.NotFoundException;
//import ru.yandex.practicum.catsgram.model.User;
//
//import java.time.Instant;
//import java.util.Collection;
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/users")
//public class UserController {
//
//    private final Map <Long, User> users = new HashMap<>();
//
//    @GetMapping
//    public Collection<User> findAll (){
//        return users.values();
//    }
//
//    @PostMapping
//    public User create (@RequestBody User user){
//        if (user.getEmail() == null || user.getEmail().isBlank()){
//            throw new ConditionsNotMetException("Имейл должен быть указан");
//        } else if (user.equals(users.get(user))) {
//            throw new DuplicatedDataException("Этот имейл уже используется");
//        }
//    }
//
//}
