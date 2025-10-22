package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface personRepo extends JpaRepository<personEntity, Integer> {

	@Query(value = "Select per_id  from person_entity where dob=:dob AND email=:email AND first_name=:first_name AND gender=:gender AND last_name=:last_name AND middle_name=:middle_name AND user_name=:user_name AND company_id=:company_id  LIMIt 1 ", nativeQuery = true)
	int findPerson(@Param("dob") String dob, @Param("email") String email, @Param("first_name") String first_name,
			@Param("gender") String gender, @Param("last_name") String last_name,
			@Param("middle_name") String middle_name, @Param("user_name") String user_name,
			@Param("company_id") String company_id);

}
