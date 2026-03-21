package org.spring.rest.demo.service;


import org.spring.rest.demo.model.User;
import org.spring.rest.demo.model.UserPrincipal;
import org.spring.rest.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        System.out.println(user.getUsername());
        System.out.println(user.getPassword());
        if(user == null){
            System.out.println("User Not Found");
            throw new UsernameNotFoundException(username);
        }
        return new UserPrincipal(user);
    }
}
