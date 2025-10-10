package com.fretecorreios.freteapi.config;

import com.fretecorreios.freteapi.entities.User;
import com.fretecorreios.freteapi.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        User us1 = new User("Rodrigo", "1234");
        User us2 = new User("Maei", "1234");

        userRepository.saveAll(Arrays.asList(us1,us2));
    }
}
