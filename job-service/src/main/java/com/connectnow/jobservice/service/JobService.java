package com.connectnow.jobservice.service;

import com.connectnow.jobservice.dto.JobRequestDto;
import com.connectnow.jobservice.dto.JobResponseDto;
import com.connectnow.jobservice.entity.Job;
import com.connectnow.jobservice.exception.JobAlreadyExistException;
import com.connectnow.jobservice.repository.JobRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository){
        this.jobRepository=jobRepository;
    }

    public JobResponseDto createJob(@Valid JobRequestDto request) {
        if(jobRepository.existsByTitleAndCompanyNameAndLocationAndRecruiterEmail(
                request.getTitle(), request.getCompanyName(), request.getLocation(), request.getRecruiterEmail())){
            throw new JobAlreadyExistException("Job already registered");
        }

        Job job=Job.builder()
                .title(request.getTitle())
                .companyName(request.getCompanyName())
                .description(request.getDescription())
                .jobType(request.getJobType())
                .location(request.getLocation())
                .experienceRequired(request.getExperienceRequired())
                .salaryRange(request.getSalaryRange())
                .build();

        Job savedJob=jobRepository.save(job);

        return JobResponseDto.builder()
                .id(savedJob.getId())
                .title(savedJob.getTitle())
                .companyName(savedJob.getCompanyName())
                .description(savedJob.getDescription())
                .jobType(savedJob.getJobType())
                .location(savedJob.getLocation())
                .recruiterEmail(savedJob.getCompanyName())
                .experienceRequired(savedJob.getExperienceRequired())
                .salaryRange(savedJob.getSalaryRange())
                .createdAt(savedJob.getCreatedAt())
                .updatedAt(savedJob.getUpdatedAt())
                .build();


    }

    public List<JobResponseDto> getAllJobs() {
        return null;
    }

    public JobResponseDto getJobById(Long id) {
        return null;
    }

    public JobResponseDto updateJob(Long id,@Valid JobRequestDto request) {
        return null;
    }

    public void deleteJob(Long id) {

    }
}
