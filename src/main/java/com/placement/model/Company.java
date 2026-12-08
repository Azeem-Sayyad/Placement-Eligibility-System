package com.placement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "companies")
public class Company {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Company name is required")
    @Column(unique = true, nullable = false)
    private String name;
    @NotNull @DecimalMin("0.0") @DecimalMax("10.0")
    private Double minCgpa;
    @NotNull @DecimalMin("0.0") @DecimalMax("100.0")
    private Double minAttendance;
    @NotNull @Min(0)
    private Integer maxBacklogs;
    @NotNull @Min(0) @Max(100)
    private Integer minSkillScore;

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String v) { name = v; }
    public Double getMinCgpa() { return minCgpa; }
    public void setMinCgpa(Double v) { minCgpa = v; }
    public Double getMinAttendance() { return minAttendance; }
    public void setMinAttendance(Double v) { minAttendance = v; }
    public Integer getMaxBacklogs() { return maxBacklogs; }
    public void setMaxBacklogs(Integer v) { maxBacklogs = v; }
    public Integer getMinSkillScore() { return minSkillScore; }
    public void setMinSkillScore(Integer v) { minSkillScore = v; }
}
