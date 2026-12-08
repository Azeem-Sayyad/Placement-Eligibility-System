package com.placement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "students")
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Roll number is required")
    @Column(unique = true, nullable = false)
    private String rollNo;
    @NotBlank(message = "Name is required")
    private String name;
    @NotNull @DecimalMin("0.0") @DecimalMax("10.0")
    private Double cgpa;
    @NotNull @DecimalMin("0.0") @DecimalMax("100.0")
    private Double attendance;
    @NotNull @Min(0)
    private Integer backlogs;
    @NotNull @Min(0) @Max(100)
    private Integer skillScore;
    private String status = "PENDING";

    public Long getId() { return id; }
    public String getRollNo() { return rollNo; }
    public void setRollNo(String v) { rollNo = v; }
    public String getName() { return name; }
    public void setName(String v) { name = v; }
    public Double getCgpa() { return cgpa; }
    public void setCgpa(Double v) { cgpa = v; }
    public Double getAttendance() { return attendance; }
    public void setAttendance(Double v) { attendance = v; }
    public Integer getBacklogs() { return backlogs; }
    public void setBacklogs(Integer v) { backlogs = v; }
    public Integer getSkillScore() { return skillScore; }
    public void setSkillScore(Integer v) { skillScore = v; }
    public String getStatus() { return status; }
    public void setStatus(String v) { status = v; }
}
