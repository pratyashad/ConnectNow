package com.connectnow.jobservice.controller;

import com.connectnow.jobservice.dto.JobRequestDto;
import com.connectnow.jobservice.dto.JobResponseDto;
import com.connectnow.jobservice.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService){
        this.jobService=jobService;
    }

    @PostMapping
    public ResponseEntity<JobResponseDto> createJob(@Valid @RequestBody JobRequestDto request){

        JobResponseDto response=jobService.createJob(request);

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

    @PutMapping("/{id}")
    public ResponseEntity<JobResponseDto> updateJob(@PathVariable Long id,@Valid @RequestBody JobRequestDto request){
        JobResponseDto response=jobService.updateJob(id,request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id){
        jobService.deleteJob(id);

        return ResponseEntity.noContent().build();
    }

}
