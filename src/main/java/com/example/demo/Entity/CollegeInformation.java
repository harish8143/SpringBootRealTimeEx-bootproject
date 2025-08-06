package com.example.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CollegeInformation {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int Id;
	private String collegeName;
	private String collegeAddress;
	
	public CollegeInformation() {
		super();
	}

	public CollegeInformation(int id, String collegeName, String collegeAddress) {
		super();
		Id = id;
		this.collegeName = collegeName;
		this.collegeAddress = collegeAddress;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public String getCollegeAddress() {
		return collegeAddress;
	}

	public void setCollegeAddress(String collegeAddress) {
		this.collegeAddress = collegeAddress;
	}

	@Override
	public String toString() {
		return "CollegeInformation [Id=" + Id + ", collegeName=" + collegeName + ", collegeAddress=" + collegeAddress
				+ "]";
	}
	
	
	
	
	
	

}
