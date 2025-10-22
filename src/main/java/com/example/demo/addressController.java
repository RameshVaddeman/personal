package com.example.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class addressController {

	@Autowired
	private addressRepo addressRepoObj;
	@Autowired
	private companyRepo companyRepoObj;

	@GetMapping("address_welcome")
	@ResponseBody
	public String welcome() {
		return "address_welcome";
	}

	@PostMapping("/addressSave")
	@ResponseBody
	public String saveAddress(addressEntity addressData, String comNum, String comName) {

		System.out.println(addressData);
		System.out.println(comNum);
		System.out.println(comName);

		Optional<companyEntity> prevData = companyRepoObj.findById(comNum);

		if (prevData.isPresent()) {
			companyEntity newData = prevData.get();

			List<addressEntity> address = newData.getAddress();
			address.add(addressData);
			newData.setAddress(address);
			companyRepoObj.save(newData);

		} else {
			System.out.println("came to else...");
			companyEntity newData = new companyEntity();
			newData.setComName(comName);
			newData.setComNum(comNum);
			List<addressEntity> address = new ArrayList<>();
			address.add(addressData);
			newData.setAddress(address);
			companyRepoObj.save(newData);
			return "New Data inserted...";
		}

//		else {
//			return "!prevData.isPresent()";
//		}

		return comNum;
	}

	@PostMapping("/addressRemove")
	@ResponseBody
	public String addressRemove(addressEntity addressData, String comNum, String comName) {

		System.out.println(addressData);
		System.out.println(comNum);
		System.out.println(comName);

		Optional<companyEntity> prevData = companyRepoObj.findById(comNum);

		if (prevData.isPresent()) {
			System.out.println("came to delete ...");
			companyEntity newData = prevData.get();

			int id = addressRepoObj.findAddress(addressData.getType(), addressData.getHouseNo(),
					addressData.getStreet(), addressData.getLandmark(), addressData.getCity(), addressData.getState(),
					addressData.getCountry(), addressData.getZipCode(), comNum );
					System.out.println("id=="+id);
			List<addressEntity>address = newData.getAddress();
			   for (int i = 0; i < address.size(); i++) {
				   System.out.println(address.get(i).getAddrId());
				   System.out.println(address.get(i).getAddrId() == id);
		            if (address.get(i).getAddrId() == id) {
		            	System.out.println("Came matched id.....");
		            	address.remove(i); // Safe removal
		            	newData.setAddress(address);
		            	companyRepoObj.save(newData);
		            	System.out.println("Came deleted.....");
		                break;
		            }
		        }

		} else {
			return "Data not found...";
		}

//		else {
//			return "!prevData.isPresent()";
//		}

		return comNum;
	}

}
