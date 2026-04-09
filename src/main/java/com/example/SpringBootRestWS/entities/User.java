package com.example.SpringBootRestWS.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer id;

    private String name;

    private String email;

    private String password;


    private String city;

}
