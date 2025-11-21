package com.cantonopera.api.controller;

import com.cantonopera.api.dto.CityDTO;
import com.cantonopera.api.entity.City;
import com.cantonopera.api.mapper.CityMapper;
import com.cantonopera.api.repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cities")
public class CityController {

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private CityMapper cityMapper;

    @GetMapping
    public ResponseEntity<List<CityDTO>> getAllCities() {
        List<City> cities = cityRepository.findAll();
        List<CityDTO> cityDTOs = cities.stream()
                .map(cityMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(cityDTOs);
    }
}
