package com.example.lab6_day23.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;


import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Employee {


//    ID , name, email , phoneNumber ,age, position, onLeave, hireDate and
//    annualLeave.


    @NotNull
    @Size(min = 3)
    private String id;
    @NotNull
    @Size(min = 5)
    @Pattern(regexp = "^[A-Za-z]+$")
   // @Pattern(regexp = "^[A-Za-z]+$")
    private String name;
    @Email
    private String email;
    @Pattern(regexp = "05\\d{8}")
    private String phoneNumber;
    @NotNull
    @Min(26)
    private int age;
    @NotNull
    @Pattern(regexp = "^(supervisor|coordinator)$", message = "Position must be either 'supervisor' or 'coordinator'")
    private String position;
    private boolean onLeave = false;
    @NotNull
    @PastOrPresent
    private LocalDate hireDate;
    @NotNull
    @Positive
    private int annualLeave;

}
