package ru.netology.rest.repository;

import org.springframework.stereotype.Repository;
import ru.netology.rest.models.User;
import ru.netology.rest.models.Authorities;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private static ArrayList<User> users;

    public UserRepository() {
        users = new ArrayList<>();
        users.add(new User("john", "pass456",
                new ArrayList<>(List.of(Authorities.READ, Authorities.DELETE))));
        users.add(new User("alice", "qwerty",
                new ArrayList<>(List.of(Authorities.READ))));
        users.add(new User("semyon", "password12345"));
    }

    public List<Authorities> getUserAuthorities(String user, String password) {
        Optional<User> userAuth = users.stream()
                .filter(userList -> {
                    return userList.getName().equals(user) && userList.getPassword().equals(password);
                }).findFirst();

        if (userAuth.isEmpty()) {
            return new ArrayList<Authorities>();
        }

        var authorities = userAuth.get().getAuthorities();
        if (authorities == null) {
            return new ArrayList<Authorities>();
        }

        return  authorities;

    }
}