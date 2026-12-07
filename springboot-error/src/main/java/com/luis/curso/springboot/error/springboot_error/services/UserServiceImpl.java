package com.luis.curso.springboot.error.springboot_error.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.luis.curso.springboot.error.springboot_error.models.domain.User;

@Service
public class UserServiceImpl implements UserService {

    private List<User> users;

    public UserServiceImpl(){
        this.users = new ArrayList<>();

        users.add(new User(1L, "Luis", "Ojeda"));
        users.add(new User(2L, "Chris", "Chaparro"));
        users.add(new User(2L, "Roberto", "Saucedo"));
    }

    @Override
    public List<User> findAll() {
        return this.users;
    }

    @Override
    public User findById(Long id) {
        return this.users.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }
}
