package com.example.demo.collegeServiceImpl;

import java.util.List;

import com.example.demo.Entity.CollegeInformation;

public interface CollegeService {

	public CollegeInformation saveCollege(CollegeInformation college);

	public List<CollegeInformation> fetchCollegeInformationList();

	public CollegeInformation fetchCollegeInformationById(int id);

	public void DeleteCollegeInformationById(int id);

	public CollegeInformation updateCollegeInformation(int id, CollegeInformation collegeInformation);

}
