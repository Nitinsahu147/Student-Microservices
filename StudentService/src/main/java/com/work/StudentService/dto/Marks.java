package com.work.StudentService.dto;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Marks {

    private Long id;
    private Long studentId;
    private Integer javaMarks;
    private Integer springMarks;
    private Integer microserviceMarks;
}