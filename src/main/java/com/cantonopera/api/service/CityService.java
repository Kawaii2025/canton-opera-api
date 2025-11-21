package com.cantonopera.api.service;

import com.cantonopera.api.entity.City;
import com.cantonopera.api.repository.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {

    private final CityRepository cityRepository;

    @Transactional(readOnly = true)
    public List<City> listAll() {
        return cityRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<City> listActive() {
        return cityRepository.findByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public City getById(Integer id) {
        return cityRepository.findById(id).orElseThrow(() -> new RuntimeException("城市不存在"));
    }

    @Transactional
    public City create(City city) {
        if (city.getName() == null || city.getName().isBlank()) {
            throw new RuntimeException("城市名称不能为空");
        }
        if (cityRepository.existsByName(city.getName())) {
            throw new RuntimeException("城市已存在");
        }
        return cityRepository.save(city);
    }

    @Transactional
    public City update(Integer id, City update) {
        City existing = getById(id);
        if (update.getName() != null) existing.setName(update.getName());
        if (update.getProvince() != null) existing.setProvince(update.getProvince());
        if (update.getDescription() != null) existing.setDescription(update.getDescription());
        if (update.getIsActive() != null) existing.setIsActive(update.getIsActive());
        return cityRepository.save(existing);
    }

    @Transactional
    public void delete(Integer id) {
        if (!cityRepository.existsById(id)) {
            throw new RuntimeException("城市不存在");
        }
        cityRepository.deleteById(id);
    }
}
