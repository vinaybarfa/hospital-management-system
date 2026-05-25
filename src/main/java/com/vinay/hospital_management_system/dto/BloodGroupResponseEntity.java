package com.vinay.hospital_management_system.dto;

import com.vinay.hospital_management_system.entity.Type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

// Here we are doing a 'Projection' , In 'Projection' when we want some field of data then we use projection
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupResponseEntity {

    private BloodGroupType bloodGroupType;
    private Long count;
}
