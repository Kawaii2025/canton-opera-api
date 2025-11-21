package com.cantonopera.api.service;

import com.cantonopera.api.entity.City;
import com.cantonopera.api.entity.Venue;
import com.cantonopera.api.repository.CityRepository;
import com.cantonopera.api.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueService {

    private final VenueRepository venueRepository;
    private final CityRepository cityRepository;

    @Transactional(readOnly = true)
    public List<Venue> listByCity(Integer cityId) {
        return venueRepository.findByCityIdAndIsActiveTrue(cityId);
    }

    @Transactional(readOnly = true)
    public Venue getById(Integer id) {
        return venueRepository.findById(id).orElseThrow(() -> new RuntimeException("场地不存在"));
    }

    @Transactional
    public Venue create(Integer cityId, Venue venue) {
        City city = cityRepository.findById(cityId).orElseThrow(() -> new RuntimeException("城市不存在"));
        venue.setCity(city);
        return venueRepository.save(venue);
    }

    @Transactional
    public Venue update(Integer id, Venue update) {
        Venue existing = getById(id);
        if (update.getName() != null) existing.setName(update.getName());
        if (update.getAddress() != null) existing.setAddress(update.getAddress());
        if (update.getPhone() != null) existing.setPhone(update.getPhone());
        if (update.getCapacity() != null) existing.setCapacity(update.getCapacity());
        if (update.getDescription() != null) existing.setDescription(update.getDescription());
        if (update.getIsActive() != null) existing.setIsActive(update.getIsActive());
        return venueRepository.save(existing);
    }

    @Transactional
    public void delete(Integer id) {
        if (!venueRepository.existsById(id)) {
            throw new RuntimeException("场地不存在");
        }
        venueRepository.deleteById(id);
    }
}
