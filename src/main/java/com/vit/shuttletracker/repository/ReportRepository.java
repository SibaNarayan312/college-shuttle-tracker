package com.vit.shuttletracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vit.shuttletracker.model.Report;

public interface ReportRepository extends JpaRepository<Report, Long> {
}