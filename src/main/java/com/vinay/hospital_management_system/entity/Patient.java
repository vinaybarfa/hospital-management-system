package com.vinay.hospital_management_system.entity;

import com.vinay.hospital_management_system.entity.Type.BloodGroupType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "patient",
        // uniqueConstraints => It means when there is same element present in the DataBase then it is not allow
        uniqueConstraints = {   // unique => Different (unique means same not allow)
                @UniqueConstraint(name = "unique_patient_email" , columnNames = {"email"}),
                @UniqueConstraint(name = "unique_patient_name_birthdate",columnNames = {"name","birthDate"})
        },
        indexes = {@Index(name = "idx_patient_name", columnList = "name")}
)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String name;
    private LocalDate birthDate;

    @Column(unique = true,nullable = false)
    private String email;
    private String gender;

    @CreationTimestamp // It will fill the current DataAndTime
    @Column(updatable = false) // Now no one can update the column
    private LocalDateTime createdAt;

    //    @ToString.Exclude // This means the blood_group column is not include in toString
    @Enumerated(EnumType.STRING) // We can also store 'enum' value & EnumType.STRING => This will store actual String
    private BloodGroupType bloodGroup;

    // Cascading => It means when we do changes in the Parent which is also appropriate in child as well.

    // Patient and Insurance has one-to-one relationship, and they will create a insurance_id  automatically
//    @OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST})    // CascadeType.PERSIST => This work when you perform save operation first time , CascadeType.MERGE => This will work we you perform update operation
    @OneToOne(cascade = {CascadeType.ALL} ,orphanRemoval = true ) // CascadeType.ALL => This work when you perform All operation(save,update,delete,refresh,detach)
    @JoinColumn(name = "patient_insurance_id") // here i am change the join column name
    private Insurance insurance;  // owing side , where Foreign key present

    // CascadeType.REMOVE => It means we Parent(Patient) is delete then child(Appointment) is also delete
    @OneToMany(mappedBy = "patient" , cascade = {CascadeType.REMOVE}, orphanRemoval = true , fetch = FetchType.EAGER ) // FetchType.EAGER => In this data load on the spot && we don't need to explicitly call getter or size method
//    @ToString.Exclude    // we can also do this
    private List<Appointment> appointments = new ArrayList<>();
}