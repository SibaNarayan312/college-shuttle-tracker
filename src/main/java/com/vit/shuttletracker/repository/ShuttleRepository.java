package com.vit.shuttletracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vit.shuttletracker.model.Shuttle;

public interface ShuttleRepository extends JpaRepository<Shuttle, Long> {
}