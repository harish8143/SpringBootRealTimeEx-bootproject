package com.example.demo.Reopsitory;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.demo.Entity.CollegeInformation;

public interface collegeRepoIn extends JpaRepository<CollegeInformation, Integer> {

}
