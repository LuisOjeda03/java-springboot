package com.luis.curso.springboot.error.springboot_error.controllers;

import com.luis.curso.springboot.error.springboot_error.services.UserServiceImpl;
import org.springframework.web.bind.annotation.RestController;

import com.luis.curso.springboot.error.springboot_error.exceptions.UserNotFoundException;
import com.luis.curso.springboot.error.springboot_error.models.domain.User;
import com.luis.curso.springboot.error.springboot_error.services.UserService;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping ("/app")
public class AppController {

    private UserService userService;

    AppController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String index(){
        //int value = 100 / 0;
        int value = Integer.parseInt("10");
        System.out.println(value);
        return "OK 202";
    }

    @GetMapping("/show/{id}")
    public User showUser(@PathVariable Long id){
        User user = userService.findById(id).orElseThrow(() -> new UserNotFoundException("Error: El usuario no existe"));
        // Optional<User> optionalUser = userService.findById(id);
        // if(optionalUser.isEmpty()) {
        //     return ResponseEntity.notFound().build();
        // }
        // System.out.println(user.getLastname());
        // return ResponseEntity.ok(optionalUser.get());
        return user;
    }
}
