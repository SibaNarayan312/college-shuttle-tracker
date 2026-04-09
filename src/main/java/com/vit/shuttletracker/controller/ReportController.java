package com.vit.shuttletracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vit.shuttletracker.model.Report;
import com.vit.shuttletracker.repository.ReportRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportRepository repo;

    public ReportController(ReportRepository repo) {
        this.repo = repo;
    }

    // ✅ Add report
    @PostMapping
    public Report addReport(@RequestBody Report report) {
        return repo.save(report);
    }

    // ✅ Get all reports (for admin)
    @GetMapping
    public List<Report> getReports() {
        return repo.findAll();
    }

    @DeleteMapping("/{id}")
    public String deleteReport(@PathVariable Long id) {
        repo.deleteById(id);
        return "Report deleted";
    }
}