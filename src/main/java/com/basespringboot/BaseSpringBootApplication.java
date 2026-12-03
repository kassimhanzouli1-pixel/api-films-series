package com.basespringboot;

import com.basespringboot.entity.UserEntity;
import com.basespringboot.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BaseSpringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(BaseSpringBootApplication.class, args);
    }

    @Bean
    public CommandLineRunner createUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            UserEntity kassim = new UserEntity();
            kassim.setUsername("kassim");
            kassim.setPassword(passwordEncoder.encode("kassim123"));
            kassim.setRole("USER");
            userRepository.save(kassim);

            UserEntity alexandra = new UserEntity();
            alexandra.setUsername("alexandra");
            alexandra.setPassword(passwordEncoder.encode("alexandra123"));
            alexandra.setRole("USER");
            userRepository.save(alexandra);
        };
    }
}