package com.example.UserService.Controller;

import com.example.UserService.Model.User;
import com.example.UserService.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService service;
    @PostMapping("users")
    public User addUser(@RequestBody User user){
        return service.AddUser(user);
    }
    @GetMapping("users")
    public List<User> getUserdetails(){
        return service.getUser();
    }
    @GetMapping("users/{Userid}")
    public User getUserbyid(@PathVariable int Userid){
        return service.getUserByid(Userid);
    }
    @DeleteMapping("user/{id}")
    public void Deletebyid(@PathVariable int id){
        service.DeleteById(id);
    }
}
