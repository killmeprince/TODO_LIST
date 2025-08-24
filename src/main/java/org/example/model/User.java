package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.repository.UserRepository;

import java.util.HashMap;
import java.util.Map;


@Setter
@Getter
public final class User {
    private int userCounter = 0;
    private final int id;
    private final String name;
    private final String password;


    private final UserRepository userRepository = new UserRepository();

    public User(String name, String password) {
        this.id = ++userCounter;
        this.name = name;
        this.password = password;
    }

}
