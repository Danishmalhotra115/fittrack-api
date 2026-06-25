package com.project.fitness.dto;


import com.project.fitness.Model.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

     @NotBlank(message = "Email is required")
     @Email(message ="Inavlid Email" )
     private String email;
     private String firstName;
     private String lastName;


     @NotBlank(message = "Password is requireed")

     private String password;
     private UserRole role;

}
