package com.vinay.hospital_management_system.repository;


import com.vinay.hospital_management_system.entity.Patient;
import com.vinay.hospital_management_system.entity.Type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {
//    @Query(value = "SELECT * FROM patient WHERE id = :id",nativeQuery = true)
//    Patient findById(long id);
    @Query("Select p from Patient p where p.bloodGroup = :bloodGroup")
    List<Patient> getByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);
    Patient findByGenderAndBirthDate(String gender, LocalDate dob);

//     group by query (With-out projection)
    @Query("SELECT p.bloodGroup, COUNT(p) FROM Patient p GROUP BY p.bloodGroup")
    List<Object[]> countEachBloodGroupType();

//      group by query (With projection)
//    @Query("Select new com.vinay.myFirstSpringBootProject.dto.BloodGroupResponseEntity(p.bloodGroup , count(p)) from Patient p group by p.bloodGroup")
//    List<BloodGroupResponseEntity> countEachBloodGroupType_With_Projection();

// Here i am using paging
    @Query("select p from Patient p")
    Page<Patient> findAllPatient_Using_Paging(Pageable pageable);

    @Transactional // @Transactional => It is necessary in the 'update' query
    @Modifying // @Modifying will say to database that i want to update patient in the database
    @Query(value = "update patient p set p.name = :name where p.id = :id",nativeQuery = true)
    int updatePatientName(@Param("name") String myname, @Param("id") int myid);


    // Query for ( N + 1 ) problem
    @Query("SELECT p from Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> findAllPatientWithAppointment();



}
