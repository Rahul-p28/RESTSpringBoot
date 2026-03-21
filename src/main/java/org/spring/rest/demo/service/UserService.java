package org.spring.rest.demo.service;


import org.spring.rest.demo.model.User;
import org.spring.rest.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;


    private BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(12);
    public User save(User user) {

        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword())); // encode the password
        return userRepository.save(user);
    }
}
