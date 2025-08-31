package com.ecom.model;


import lombok.Data;

@Data
public class BussinessDetails {

    private String businessName;
    private String businessEmail;
    private String businessMobile;
    private String businessAddress;
    private String logo;
    private String banner; // Optional, if the business has an email address
}
