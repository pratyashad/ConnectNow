package com.connectnow.jobservice.repository;

import com.connectnow.jobservice.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    boolean existsByTitleAndCompanyNameAndLocationAndRecruiterEmail(String title,String companyName,String location,String recruiterEmail);

}
