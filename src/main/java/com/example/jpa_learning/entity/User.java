package com.example.jpa_learning.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // @Getter(AccessLevel.NONE) //Avoids universal getter
    @Setter(AccessLevel.NONE) //Avoids universal setter
    private long id;

    @Column(nullable = false,length = 1000)
    private String name;

    @Column(nullable = false,unique = true)
    private String email;

    public User(){

    };
}
