package com.project3.employees.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EmployeeRequest {
    @NotBlank(message = "First name is mandatory")
    @Size(min = 2, max = 20,message = "Firstname character is between 5 and 50")
    private String firstname;
    @NotBlank(message = "Last name is mandatory")
    @Size(min = 2, max = 20,message = "Last name character is between 5 and 50")
    private  String lastname;
    @NotBlank(message = "Email is mandatory")
    @Email(message = "Please provide valid email address")
    private String email;

    public EmployeeRequest(String firstname, String lastname, String email) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
