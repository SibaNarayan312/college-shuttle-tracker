package com.vit.shuttletracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vit.shuttletracker.model.Report;
import com.vit.shuttletracker.repository.ReportRepository;

@Service
public class ReportService {

    private final ReportRepository repo;

    public ReportService(ReportRepository repo) {
        this.repo = repo;
    }

    public Report addReport(Report report){
        return repo.save(report);
    }

    public List<Report> getAllReports(){
        return repo.findAll();
    }
}