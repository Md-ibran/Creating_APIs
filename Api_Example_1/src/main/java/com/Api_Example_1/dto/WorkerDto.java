package com.Api_Example_1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class WorkerDto {

    @Size(min = 2, message = "Should be atlkeast 2 character or more")
    private String name;

    @Email
    private String email;

    @Size(min = 10,max = 10,message = "Invalid Number Please Recheck")
    private String mobile;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
