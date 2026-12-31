package com.connectnow.jobservice.controller;

import com.connectnow.jobservice.dto.JobRequestDto;
import com.connectnow.jobservice.dto.JobResponseDto;
import com.connectnow.jobservice.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService){
        this.jobService=jobService;
    }

    @PreAuthorize("hasRole('RECRUITER')")
    @PostMapping
    public ResponseEntity<JobResponseDto> createJob(@Valid @RequestBody JobRequestDto request, Authentication authentication){

        JobResponseDto response=jobService.createJob(request,authentication.getName());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<JobResponseDto>> getAllJobs(){
        List<JobResponseDto> response=jobService.getAllJobs();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponseDto> getJobById(@PathVariable Long id){
        JobResponseDto response=jobService.getJobById(id);

        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole('ADMIN') or @jobAuthorizationService.isOwner(#p0, authentication.name)")
    @PutMapping("/{id}")
    public ResponseEntity<JobResponseDto> updateJob(@PathVariable Long id,@Valid @RequestBody JobRequestDto request){
        JobResponseDto response=jobService.updateJob(id,request);

        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole('ADMIN') or @jobAuthorizationService.isOwner(#p0, authentication.name)")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id){
        jobService.deleteJob(id);

        return ResponseEntity.noContent().build();
    }

}
