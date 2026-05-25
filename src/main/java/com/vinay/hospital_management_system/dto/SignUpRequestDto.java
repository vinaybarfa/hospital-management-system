package com.vinay.hospital_management_system.dto;

import com.vinay.hospital_management_system.entity.Type.RoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequestDto {

    private String username;
    private String password;
    private String name;
    private Set<RoleType> roles = new HashSet<>();


}
