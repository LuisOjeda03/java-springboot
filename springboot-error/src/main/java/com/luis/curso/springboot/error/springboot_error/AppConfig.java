package com.luis.curso.springboot.error.springboot_error;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.luis.curso.springboot.error.springboot_error.models.domain.User;

@Configuration
public class AppConfig {

    @Bean
    List<User> users(){
        List<User> users = new ArrayList<>();
        users.add(new User(1L, "Luis", "Ojeda"));
        users.add(new User(2L, "Chris", "Chaparro"));
        users.add(new User(2L, "Roberto", "Saucedo"));
        return users;
    }
}
