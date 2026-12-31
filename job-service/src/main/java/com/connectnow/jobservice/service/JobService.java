package com.connectnow.jobservice.service;

import com.connectnow.jobservice.dto.JobRequestDto;
import com.connectnow.jobservice.dto.JobResponseDto;
import com.connectnow.jobservice.entity.Job;
import com.connectnow.jobservice.exception.JobAlreadyExistException;
import com.connectnow.jobservice.exception.JobDoesNotExistException;
import com.connectnow.jobservice.repository.JobRepository;
import jakarta.validation.Valid;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository){
        this.jobRepository=jobRepository;
    }

    public JobResponseDto createJob(@Valid JobRequestDto request, String recruiterEmail) {
        if(jobRepository.existsByTitleAndCompanyNameAndLocationAndRecruiterEmail(
                request.getTitle(), request.getCompanyName(), request.getLocation(), recruiterEmail)){
            throw new JobAlreadyExistException("Job already registered");
        }

        Job job=Job.builder()
                .title(request.getTitle())
                .companyName(request.getCompanyName())
                .description(request.getDescription())
                .jobType(request.getJobType())
                .location(request.getLocation())
                .recruiterEmail(recruiterEmail)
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

        List<Job> jobs=jobRepository.findAll();

        return jobs.stream()
                .map(job->JobResponseDto.builder()
                        .id(job.getId())
                        .title(job.getTitle())
                        .companyName(job.getCompanyName())
                        .description(job.getDescription())
                        .jobType(job.getJobType())
                        .location(job.getLocation())
                        .recruiterEmail(job.getRecruiterEmail())
                        .experienceRequired(job.getExperienceRequired())
                        .salaryRange(job.getSalaryRange())
                        .createdAt(job.getCreatedAt())
                        .updatedAt(job.getUpdatedAt())
                        .build())
                .collect(Collectors.toList());
    }

    public JobResponseDto getJobById(Long id) {

        Job job=jobRepository.findById(id).orElseThrow(()-> new JobDoesNotExistException("No job with ID: "+ id));

        return JobResponseDto.builder()
                .id(job.getId())
                .title(job.getTitle())
                .companyName(job.getCompanyName())
                .description(job.getDescription())
                .jobType(job.getJobType())
                .location(job.getLocation())
                .recruiterEmail(job.getRecruiterEmail())
                .experienceRequired(job.getExperienceRequired())
                .salaryRange(job.getSalaryRange())
                .createdAt(job.getCreatedAt())
                .updatedAt(job.getUpdatedAt())
                .build();
    }

    public JobResponseDto updateJob(Long id,@Valid JobRequestDto updateRequest) {

        Job job=jobRepository.findById(id).orElseThrow(()-> new JobDoesNotExistException("No job with ID: "+ id));

        job.setTitle(updateRequest.getTitle());
        job.setDescription(updateRequest.getDescription());
        job.setCompanyName(updateRequest.getCompanyName());
        job.setLocation(updateRequest.getLocation());
        job.setJobType(updateRequest.getJobType());
        job.setExperienceRequired(updateRequest.getExperienceRequired());
        job.setSalaryRange(updateRequest.getSalaryRange());

        Job savedJob=jobRepository.save(job);

        return JobResponseDto.builder()
                .id(savedJob.getId())
                .title(savedJob.getTitle())
                .companyName(savedJob.getCompanyName())
                .description(savedJob.getDescription())
                .jobType(savedJob.getJobType())
                .location(savedJob.getLocation())
                .recruiterEmail(savedJob.getRecruiterEmail())
                .experienceRequired(savedJob.getExperienceRequired())
                .salaryRange(savedJob.getSalaryRange())
                .createdAt(savedJob.getCreatedAt())
                .updatedAt(savedJob.getUpdatedAt())
                .build();
    }

    public void deleteJob(Long id) {

        Job job=jobRepository.findById(id).orElseThrow(()-> new JobDoesNotExistException("No job with ID: "+ id));

        jobRepository.delete(job);

    }
}
