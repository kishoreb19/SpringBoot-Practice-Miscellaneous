package com.example.HospitalManagementApplication;

import com.example.HospitalManagementApplication.dto.BloodGroupCountDto;
import com.example.HospitalManagementApplication.entity.Patient;
import com.example.HospitalManagementApplication.entity.type.BloodGroupType;
import com.example.HospitalManagementApplication.repository.PatientRepository;
import com.example.HospitalManagementApplication.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class HospitalManagementApplicationTests {


	@Autowired
	private  PatientService patientService;

	@Autowired
	private PatientRepository patientRepository;

	@Test
	void contextLoads() {
	}

	@Test
	public void testTransactionMethods(){
		Patient patient = patientService.getPatientById(1L);
		System.out.println(patient);
	}

	@Test
	public void testJPAQueryMethods(){
		//Read more about JPA Query Methods here
		//https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html

		Patient p1 = patientRepository.findByName("Diya Patel");
		System.out.println(p1);

		Optional<Patient> p2 = patientRepository.findByBirthDateOrEmail(LocalDate.of(1993,7,11),
				"kabir&singh@example.com");
		System.out.println(p2.get());

		List<Patient> p3 = patientRepository.findBybirthDateBetween(LocalDate.of(1991,1,1),
				LocalDate.of(1997,1,1));
		for(Patient p : p3){
			System.out.println(p);
		}

		List<Patient> p4 = patientRepository.findBycreatedAtIsNull();
		p4.forEach(patient -> {
			System.out.println(patient);
		});

		List<Patient> p5 = patientRepository.findByIdIn(List.of(3L,2L,4L));
		p5.forEach(patient -> {
			System.out.println(patient);
		});

	}

	@Test
	public void testQueryMethods(){
		List<Patient> p1 = patientRepository.getPatientsByBloodGroupType(BloodGroupType.O_POSITIVE);
		p1.forEach(patient -> System.out.println(patient));

		List<Patient> p2 = patientRepository.findByBornAfterDate(LocalDate.of(1991,1,1));
		p2.forEach(patient -> System.out.println(patient));

		//GroupBy Query
		List<Object[]> p3 = patientRepository.countEachBloodGroupType();
		for(Object[] obj : p3){
			System.out.println(obj[0]+" "+obj[1]);
		}

		//Projection
		List<BloodGroupCountDto> p4 = patientRepository.countEachBloodGroupType_Projection();
		p4.forEach(bloodGroupCountDto -> System.out.println(bloodGroupCountDto));

		List<Patient> p5 = patientRepository.getPatientsSQLQuery();
		p5.forEach(patient -> System.out.println(patient));

		//UPDATE Query
		int rowsAffected = patientRepository.updatePatientName("Rohan Verma",3L);
		System.out.println("Rows Affected: "+rowsAffected);

		//Pagination
		Page<Patient> patients = patientRepository.getAllPatients(PageRequest.of(0,2,
				Sort.by("patient_name")));
		patients.forEach(patient -> System.out.println(patient));
	}
}