package com.example.demo.collegeServiceImpl;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.Entity.CollegeInformation;
import com.example.demo.Reopsitory.collegeRepoIn;


@Service
public class CollegeServiceImpl implements CollegeService{

	@Autowired
	private collegeRepoIn collegeRepo;
	
	
	@Override
	public CollegeInformation saveCollege(CollegeInformation college) {
		// TODO Auto-generated method stub
		return collegeRepo.save(college);
	}


	
	@Override
	public List<CollegeInformation> fetchCollegeInformationList() {
		// TODO Auto-generated method stub
		return collegeRepo.findAll();
	}



	@Override
	public CollegeInformation fetchCollegeInformationById(int id) {
		// TODO Auto-generated method stub
		return collegeRepo.findById(id).get();
	}



	@Override
	public void DeleteCollegeInformationById(int id) {
		// TODO Auto-generated method stub
		collegeRepo.deleteById(id);
	}



	@Override
	public CollegeInformation updateCollegeInformation(int id, CollegeInformation collegeInformation) {
		// TODO Auto-generated method stub
		CollegeInformation ci=collegeRepo.findById(id).get();
		
		
			if(Objects.nonNull(collegeInformation.getCollegeName())&&
					!"".equalsIgnoreCase(collegeInformation.getCollegeName())) {
				ci.setCollegeName(collegeInformation.getCollegeName());
			}
			
			if(Objects.nonNull(collegeInformation.getCollegeAddress())&&
					!"".equalsIgnoreCase(collegeInformation.getCollegeAddress())) {
				ci.setCollegeAddress(collegeInformation.getCollegeAddress());
			}
		
		
		return collegeRepo.save(ci);
	}

}
