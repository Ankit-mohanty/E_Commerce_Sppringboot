package com.ecom.controller;


import com.ecom.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeControllerHandler {

    @GetMapping
    public ApiResponse home() {
        ApiResponse apiResponse=new ApiResponse();
        apiResponse.setMessage("Welcome to E-commerce Multivender Application");
        return apiResponse;
    }
}
