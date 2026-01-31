package com.rotest.spring_security_01.service;

import com.rotest.spring_security_01.model.UserPrincipal;
import com.rotest.spring_security_01.model.Users;
import com.rotest.spring_security_01.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users user =userRepo.findByUsername(username);
        if(user==null){
            System.out.println("user not found");
            throw new UsernameNotFoundException("User 404");
        }

        UserDetails userDetails = new UserPrincipal(user);

        return userDetails;
    }
}
