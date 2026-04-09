package com.example.SpringBootRestWS.Service;

import com.example.SpringBootRestWS.Repository.UserRepository;
import com.example.SpringBootRestWS.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
     private UserRepository userRepository;
    @Override
    public User createUser(User user) {
        return userRepository.save(user);

    }

    @Override
    public List<User> getAllUsers() {
       return userRepository.findAll();
    }

    @Override
    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public User updateUser(Integer id, User user) {
       User userData =userRepository.findById(id).orElse(null);
     if(userData!=null){
      return userRepository.save(user);
     }else {
          throw new RuntimeException("user not found with id : "+id);
     }
    }

    @Override
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }


}
