package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.Entity.CollegeInformation;
import com.example.demo.collegeServiceImpl.CollegeService;



@RestController
public class CollegeController {
	
	@Autowired
	private CollegeService collegeService;
	
	@PostMapping("/college")
	public CollegeInformation saveCollege(@RequestBody  CollegeInformation college) {
		return collegeService.saveCollege(college);
		
	}
	@GetMapping("/college")
	public List<CollegeInformation> fetchCollegeInformationList(){
		return collegeService.fetchCollegeInformationList();	
	}
	
	@GetMapping("/college/{id}")
	public CollegeInformation fetchCollegeInformationbyId(@PathVariable("id")int Id) {
		return collegeService.fetchCollegeInformationById(Id);
		
	}
	@DeleteMapping("/college/{id}")
	public String DeleteCollegeInformationById(@PathVariable("id")int Id) {
		collegeService.DeleteCollegeInformationById(Id);
		return "Data Deleted Sucessfully";
	}
	
	@PutMapping("/college/{id}")
	public CollegeInformation updateCollegeInformation(@PathVariable("id") int Id,@RequestBody CollegeInformation collegeInformation) {
		return collegeService.updateCollegeInformation(Id,collegeInformation);
	}

}
