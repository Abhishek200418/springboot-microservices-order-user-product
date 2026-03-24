package com.example.UserService.Service;

import com.example.UserService.Model.User;
import com.example.UserService.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;

    public User AddUser(User user){
        return repo.save(user);
    }
    public List<User> getUser(){
        return repo.findAll();
    }
    public User getUserByid(int Userid){
       return repo.findById(Userid).orElse(null);
    }
    public void DeleteById(int id){
        repo.deleteById(id);
    }

}
