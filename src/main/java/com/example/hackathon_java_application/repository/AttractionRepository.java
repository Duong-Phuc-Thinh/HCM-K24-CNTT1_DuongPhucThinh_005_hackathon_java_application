package com.example.hackathon_java_application.repository;

import com.example.hackathon_java_application.model.Attraction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class AttractionRepository {
    private final List<Attraction> attractions = new ArrayList<>();
    private Long currentId = 1L;

    public List<Attraction> findAll() {
        return new ArrayList<>(attractions);
    }

    public Optional<Attraction> findById(Long id) {
        return attractions.stream()
                .filter(attraction -> attraction.getId().equals(id))
                .findFirst();
    }

    public void save(Attraction attraction) {
        if (attraction.getId() == null) {
            attraction.setId(currentId++);
            attractions.add(attraction);
            return;
        }

        for (int i = 0; i < attractions.size(); i++) {
            if (attractions.get(i).getId().equals(attraction.getId())) {
                attractions.set(i, attraction);
                return;
            }
        }

        attractions.add(attraction);
    }

    public void deleteById(Long id) {
        attractions.removeIf(attraction -> attraction.getId().equals(id));
    }
}
