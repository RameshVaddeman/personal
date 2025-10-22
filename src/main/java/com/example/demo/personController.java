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
public class personController {

	@Autowired
	private personRepo personRepoObj;
	@Autowired
	private companyRepo companyRepoObj;

	@GetMapping("person_welcome")
	@ResponseBody
	public String welcome() {
		return "person_welcome";
	}

	@PostMapping("/personSave")
	@ResponseBody
	public String saveAddress(personEntity personData, String comNum, String comName) {

		System.out.println(personData);
		System.out.println(comNum);
		System.out.println(comName);

		Optional<companyEntity> prevData = companyRepoObj.findById(comNum);

		if (prevData.isPresent()) {
			companyEntity newData = prevData.get();

			List<personEntity> person = newData.getPerson();
			person.add(personData);
			newData.setPerson(person);
			companyRepoObj.save(newData);

		} else {
			System.out.println("came to else...");
			companyEntity newData = new companyEntity();
			newData.setComName(comName);
			newData.setComNum(comNum);
			List<personEntity> person = new ArrayList<>();
			person.add(personData);
			newData.setPerson(person);
			companyRepoObj.save(newData);
			return "New Data inserted...";
		}

//		else {
//			return "!prevData.isPresent()";
//		}

		return comNum;
	}

	@PostMapping("/personRemove")
	@ResponseBody
	public String addressRemove(personEntity personData, String comNum, String comName) {

		System.out.println(personData);
		System.out.println(comNum);
		System.out.println(comName);

		Optional<companyEntity> prevData = companyRepoObj.findById(comNum);

		if (prevData.isPresent()) {
			System.out.println("came to delete ...");
			companyEntity newData = prevData.get();

			int id = personRepoObj.findPerson(personData.getDob(), personData.getEmail(), personData.getFirstName(),
					personData.getGender(), personData.getLastName(), personData.getMiddleName(),
					personData.getUserName(), comNum);
			System.out.println("id==" + id);
			List<personEntity> person = newData.getPerson();
			for (int i = 0; i < person.size(); i++) {
				System.out.println(person.get(i).getPerId());
				System.out.println(person.get(i).getPerId() == id);
				if (person.get(i).getPerId() == id) {
					System.out.println("Came matched id.....");
					person.remove(i); // Safe removal
					personRepoObj.deleteById(id);
					newData.setPerson(person);
					companyRepoObj.save(newData);
					System.out.println("Came deleted.....");
					break;
				}
			}

		} else {
			return "Data not found...";
		}

		return comNum;
	}

}
