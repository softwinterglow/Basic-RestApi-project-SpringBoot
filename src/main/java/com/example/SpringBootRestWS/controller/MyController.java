package com.example.SpringBootRestWS.controller;


import com.example.SpringBootRestWS.Service.UserService;
import com.example.SpringBootRestWS.entities.User;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class MyController {

  @Autowired
  private UserService userservice;

  @GetMapping("/user")
  public List<User> getUserDetails(User user){
      return userservice.getAllUsers();
  }

  @GetMapping("user/{id}")
  public ResponseEntity<User> getUserById(@PathVariable Integer id){
      User user = userservice.getUserById(id);

      if(user !=null){
          return ResponseEntity.ok().body(user);
      }else {
          return ResponseEntity.notFound().build();
      }
  }

     @PostMapping("/user")
    public User addUser(@RequestBody User user){
       return userservice.createUser(user);
    }

    @PutMapping("/user/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Integer id, @RequestBody User user){
      User updatedUser= userservice.updateUser(id,user);
      if(updatedUser !=null){
          return ResponseEntity.ok(updatedUser);
      }else{
          return ResponseEntity.notFound().build();
      }
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id){
        userservice.deleteUser(id);
        return ResponseEntity.noContent().build();
    }


}
