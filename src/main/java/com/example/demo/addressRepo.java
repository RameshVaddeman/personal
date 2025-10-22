package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface addressRepo extends JpaRepository<addressEntity , Integer> {
	
	@Query(value = "SELECT addr_id FROM address_entity " +
		       "WHERE type = :type AND house_no = :houseNo AND street = :street " +
		       "AND landmark = :landmark AND city = :city AND state = :state " +
		       "AND country = :country AND zip_code = :zipCode AND company_id =:comId LIMIT 1", 
		       nativeQuery = true)
		Integer findAddress(
		        @Param("type") String type,
		        @Param("houseNo") String houseNo,
		        @Param("street") String street,
		        @Param("landmark") String landmark,
		        @Param("city") String city,
		        @Param("state") String state,
		        @Param("country") String country,
		        @Param("zipCode") String zipCode,
				@Param("comId")String comId);

	
	

}
