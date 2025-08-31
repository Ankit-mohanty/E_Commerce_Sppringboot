package com.ecom.controller;


import com.ecom.model.User;
import com.ecom.repository.UserRepository;
import com.ecom.response.AuthResponse;
import com.ecom.response.SignUpRequest;
import com.ecom.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private  final UserRepository userRepository;
    private final AuthService authService;

    @PostMapping("/signUp")
    public ResponseEntity<AuthResponse> createHandler(@RequestBody SignUpRequest signUpRequest){
        String jwt= authService.createUser(signUpRequest);
        AuthResponse res=new AuthResponse();
        res.setJwt(jwt);
        res.setMessage("Welcome aboard! \uD83C\uDF89 Registration successful.");
return ResponseEntity.ok(res);
    }
}
