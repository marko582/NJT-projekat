package com.markomijailovic20220034.njt.dto;

import lombok.*;

import java.util.Set;

@Data
@AllArgsConstructor
public class UserDTO {

    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String oldPassword;
    private String newPassword;
}
