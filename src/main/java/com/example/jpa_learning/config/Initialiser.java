package com.example.jpa_learning.config;

import com.example.jpa_learning.entity.User;
import com.example.jpa_learning.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
public class Initialiser {
    @Bean
    CommandLineRunner test(UserRepository userRepository){
        return args -> {
          User user = new User();
          user.setName("Suhel Mujawar");
          user.setEmail("suhelmujawar3269@gmail.com");
          User saved = userRepository.save(user);
          System.out.println("User id is:"+saved.getId());
        };
    }
}
