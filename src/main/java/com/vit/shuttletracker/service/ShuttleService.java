package com.vit.shuttletracker.service;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.vit.shuttletracker.model.Shuttle;
import com.vit.shuttletracker.repository.ShuttleRepository;

import com.vit.shuttletracker.repository.ShuttleRepository;

@Service
public class ShuttleService {

    @Autowired
    private ShuttleRepository shuttleRepository;

    private Random random = new Random();

    public Shuttle addShuttle(Shuttle shuttle) {
        return shuttleRepository.save(shuttle);
    }

    public List<Shuttle> getAllShuttles() {
        return shuttleRepository.findAll();
    }

    public Shuttle getShuttleById(Long id) {
        return shuttleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shuttle not found"));
    }

    public Shuttle updateShuttle(Long id, Shuttle updatedShuttle) {
        Shuttle shuttle = getShuttleById(id);

        shuttle.setShuttleNumber(updatedShuttle.getShuttleNumber());
        shuttle.setRoute(updatedShuttle.getRoute());
        shuttle.setLatitude(updatedShuttle.getLatitude());
        shuttle.setLongitude(updatedShuttle.getLongitude());
        shuttle.setCapacity(updatedShuttle.getCapacity());
        shuttle.setOccupancy(updatedShuttle.getOccupancy());
        shuttle.setStatus(updatedShuttle.getStatus());

        return shuttleRepository.save(shuttle);
    }

    public String deleteShuttle(Long id) {
        shuttleRepository.deleteById(id);
        return "Deleted successfully";
    }

    @Scheduled(fixedRate = 5000)
    public void updateShuttleLocations() {
        List<Shuttle> shuttles = shuttleRepository.findAll();

        for (Shuttle shuttle : shuttles) {
            double newLat = shuttle.getLatitude() + (random.nextDouble() - 0.5) / 100;
            double newLong = shuttle.getLongitude() + (random.nextDouble() - 0.5) / 100;

            shuttle.setLatitude(newLat);
            shuttle.setLongitude(newLong);
        }

        shuttleRepository.saveAll(shuttles);
    }
}