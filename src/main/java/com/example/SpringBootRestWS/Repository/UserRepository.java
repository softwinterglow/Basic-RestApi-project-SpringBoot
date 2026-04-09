package com.example.SpringBootRestWS.Repository;

import com.example.SpringBootRestWS.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {

}
