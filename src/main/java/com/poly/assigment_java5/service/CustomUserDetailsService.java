package com.poly.assigment_java5.service;

import com.poly.assigment_java5.dao.AccountDAO;
import com.poly.assigment_java5.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AccountDAO accountDAO;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account = accountDAO.findById(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        if (!account.getActivated()) {
            throw new UsernameNotFoundException("Account is not activated");
        }

        return new org.springframework.security.core.userdetails.User(
                account.getUsername(),
                account.getPassword(),
                account.getActivated(),
                true, true, true,
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + account.getRoleString()))
        );
    }
}