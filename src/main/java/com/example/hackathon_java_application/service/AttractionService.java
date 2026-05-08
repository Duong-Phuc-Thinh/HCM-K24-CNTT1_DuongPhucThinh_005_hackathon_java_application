package com.example.hackathon_java_application.service;

import com.example.hackathon_java_application.model.Attraction;
import com.example.hackathon_java_application.repository.AttractionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class AttractionService {
    private final AttractionRepository attractionRepository;

    public AttractionService(AttractionRepository attractionRepository) {
        this.attractionRepository = attractionRepository;
    }

    public List<Attraction> findAll() {
        return attractionRepository.findAll();
    }

    public List<Attraction> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }

        String normalizedKeyword = keyword.trim().toLowerCase(Locale.ROOT);
        return attractionRepository.findAll().stream()
                .filter(attraction -> containsIgnoreCase(attraction.getName(), normalizedKeyword)
                        || containsIgnoreCase(attraction.getLocation(), normalizedKeyword))
                .toList();
    }

    public Optional<Attraction> findById(Long id) {
        return attractionRepository.findById(id);
    }

    public void save(Attraction attraction) {
        attractionRepository.save(attraction);
    }

    public void deleteById(Long id) {
        attractionRepository.deleteById(id);
    }

    private boolean containsIgnoreCase(String value, String keyword) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(keyword);
    }
}
