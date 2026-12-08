package com.example.HospitalManagementApplication.repository;

import com.example.HospitalManagementApplication.dto.BloodGroupCountDto;
import com.example.HospitalManagementApplication.entity.Patient;
import com.example.HospitalManagementApplication.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public interface PatientRepository extends JpaRepository<Patient,Long> {


    //JPA Query Methods
    //Return type can be anything the function will adjust itself
    Patient findByName(String name);

    Optional<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);

    List<Patient> findBybirthDateBetween(LocalDate start, LocalDate end);

    List<Patient> findBycreatedAtIsNull();

    List<Patient> findByIdIn(List<Long> ids);


    //JPQL Query
    //In JPQL, follow entity's field names (birthDate) not field names (birth_date) of the sql table
    @Query("SELECT p FROM Patient p WHERE p.bloodGroupType = ?1")
    List<Patient> getPatientsByBloodGroupType(@Param("bloodGroupType") BloodGroupType bloodGroupType);

    @Query("SELECT p FROM Patient p WHERE p.birthDate > :birthDate")
    List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate dob);

    //Group By Clause in JPQL
    @Query("SELECT p.bloodGroupType, COUNT(p) FROM Patient p GROUP BY p.bloodGroupType")
    List<Object[]> countEachBloodGroupType();

    //Projection
    //Projection doesn't work on native queries
    @Query("SELECT new com.example.HospitalManagementApplication.dto.BloodGroupCountDto(p.bloodGroupType,COUNT(p)) FROM Patient p GROUP BY p.bloodGroupType")
    List<BloodGroupCountDto> countEachBloodGroupType_Projection();

    //Native Query
    @Query(value = "SELECT * FROM patient", nativeQuery = true)
    List<Patient> getPatientsSQLQuery();

    //Pagination
    //It helps to load certain no. of records, instead of loading all records at once.
    @Query(value = "SELECT * FROM patient", nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);

    //UPDATE Query
    //@Modifying → tells Spring Data that this query modifies data (it’s not a SELECT).
    //@Transactional → ensures the update runs inside a transaction (required for data modification).
    @Transactional
    @Modifying
    @Query("UPDATE Patient p SET p.name = :name WHERE p.id = :id")
    int updatePatientName(@Param("name") String name, @Param("id") Long id);



}
