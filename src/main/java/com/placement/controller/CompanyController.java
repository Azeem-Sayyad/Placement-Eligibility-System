package com.placement.controller;

import com.placement.exception.ApiException;
import com.placement.model.Company;
import com.placement.repository.*;
import com.placement.service.EligibilityService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CompanyController {
    public record Result(Long studentId, Long companyId, List<String> reasons) { }

    private final CompanyRepository companies;
    private final StudentRepository students;
    private final EligibilityService eligibility;

    public CompanyController(CompanyRepository companies, StudentRepository students,
                             EligibilityService eligibility) {
        this.companies = companies;
        this.students = students;
        this.eligibility = eligibility;
    }

    @GetMapping("/companies")
    public List<Company> all() { return companies.findAll(); }

    @PostMapping("/companies")
    @ResponseStatus(HttpStatus.CREATED)
    public Company add(@Valid @RequestBody Company c) {
        if (companies.existsByName(c.getName()))
            throw new ApiException(HttpStatus.CONFLICT, "Company already exists");
        return companies.save(c);
    }

    @DeleteMapping("/companies/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        if (!companies.existsById(id)) throw new ApiException(HttpStatus.NOT_FOUND, "Company not found");
        companies.deleteById(id);
    }

    @GetMapping("/eligibility")
    public List<Result> matrix() {
        List<Company> list = companies.findAll();
        return students.findAll().stream()
                .flatMap(s -> list.stream()
                        .map(c -> new Result(s.getId(), c.getId(), eligibility.reasons(s, c))))
                .toList();
    }

    @PostMapping("/students/{studentId}/companies/{companyId}/notify")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void check(@PathVariable("studentId") Long studentId, @PathVariable("companyId") Long companyId) {
        eligibility.evaluate(studentId, companyId);
    }
}
