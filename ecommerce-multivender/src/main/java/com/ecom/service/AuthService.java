package com.ecom.service;

import com.ecom.model.User;
import com.ecom.response.SignUpRequest;
import org.springframework.http.ResponseEntity;

public interface AuthService {

    String createUser(SignUpRequest req);
}
