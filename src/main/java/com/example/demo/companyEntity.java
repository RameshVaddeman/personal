package com.example.demo;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class companyEntity {

	@Id
	private String comNum;
	private String comName;
	@OneToMany(cascade = CascadeType.ALL , orphanRemoval = true)
	@JoinColumn(name="companyId")
	private List<addressEntity> address;
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="companyId")
	private List<personEntity> person;

	public String getComNum() {
		return comNum;
	}

	public void setComNum(String comNum) {
		this.comNum = comNum;
	}

	public String getComName() {
		return comName;
	}

	public void setComName(String comName) {
		this.comName = comName;
	}

	public List<addressEntity> getAddress() {
		return address;
	}

	public void setAddress(List<addressEntity> address) {
		this.address = address;
	}

	public List<personEntity> getPerson() {
		return person;
	}

	public void setPerson(List<personEntity> person) {
		this.person = person;
	}

	@Override
	public String toString() {
		return "companyEntity [comNum=" + comNum + ", comName=" + comName + ", address=" + address + ", person="
				+ person + "]";
	}

}
