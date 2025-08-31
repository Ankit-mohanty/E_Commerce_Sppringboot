package com.ecom.service.impl;

import com.ecom.domain.USER_ROLE;
import com.ecom.model.User;
import com.ecom.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailService implements UserDetailsService {
    private UserRepository userRepository;
    private static final String SELLER_PREFIX = "seller_";

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (username.startsWith(SELLER_PREFIX)) {
            String sellerUsername = username.substring(SELLER_PREFIX.length());
            return userRepository.findBySellerUsername(sellerUsername)
                    .orElseThrow(() -> new UsernameNotFoundException("Seller not found with username: " + sellerUsername));
        } else {
            User user = userRepository.findByEmail(username);
            if (user != null) {
                return buildUserDetails(user.getEmail(), user.getPassword(), user.getUserRole());
            } else {
                throw new UsernameNotFoundException("User not found with email: " + username);
            }
        }
        throw new UsernameNotFoundException("User not found with Email: " + username);
    }

    private UserDetails buildUserDetails(String email, String password, USER_ROLE userRole) {
        if (userRole == null) userRole = USER_ROLE.ROLE_CUSTOMER;
        List<GrantedAuthority> authorityList = new ArrayList<>();
        authorityList.add(new SimpleGrantedAuthority("ROLE_" + userRole));
        return new org.springframework.security.core.userdetails.User(email, password, authorityList);
    }
}