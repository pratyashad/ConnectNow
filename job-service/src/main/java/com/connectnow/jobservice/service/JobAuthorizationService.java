package com.connectnow.jobservice.service;

import com.connectnow.jobservice.repository.JobRepository;
import org.springframework.stereotype.Component;

@Component
public class JobAuthorizationService {

    private final JobRepository jobRepository;

    public JobAuthorizationService(JobRepository jobRepository){
        this.jobRepository=jobRepository;
    }

    public boolean isOwner(Long id,String email ){

        return jobRepository.findById(id)
                .map(job->job.getRecruiterEmail().equalsIgnoreCase(email))
                .orElse(false);
    }
}
