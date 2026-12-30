package com.connectnow.jobservice.dto;

import com.connectnow.jobservice.enums.JobType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobResponseDto {

    private Long id;

    private String title;

    private String description;

    private String companyName;

    private String location;

    private JobType jobType;

    private String experienceRequired;

    private String salaryRange;

    private String recruiterEmail;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
