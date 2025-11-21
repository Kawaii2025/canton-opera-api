package com.cantonopera.api.service;

import com.cantonopera.api.dto.CreatePerformanceRequest;
import com.cantonopera.api.dto.PerformanceDTO;
import com.cantonopera.api.entity.*;
import com.cantonopera.api.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PerformanceService {

    private final PerformanceRepository performanceRepository;
    private final CityRepository cityRepository;
    private final VenueRepository venueRepository;
    private final TroupeRepository troupeRepository;
    private final ProductionRepository productionRepository;

    @Transactional(readOnly = true)
    public List<PerformanceDTO> getAllPerformances() {
        return performanceRepository.findAllWithDetails().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PerformanceDTO getPerformanceById(Integer id) {
        Performance p = performanceRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new RuntimeException("演出不存在，ID: " + id));
        return toDto(p);
    }

    @Transactional
    public PerformanceDTO createPerformance(CreatePerformanceRequest req) {
        City city = cityRepository.findById(req.getCityId()).orElseThrow(() -> new RuntimeException("城市不存在"));
        Venue venue = venueRepository.findById(req.getVenueId()).orElseThrow(() -> new RuntimeException("场地不存在"));
        Troupe troupe = troupeRepository.findById(req.getTroupeId()).orElseThrow(() -> new RuntimeException("剧团不存在"));
        Production production = productionRepository.findById(req.getProductionId()).orElseThrow(() -> new RuntimeException("剧目不存在"));

        Performance p = Performance.builder()
                .city(city)
                .venue(venue)
                .troupe(troupe)
                .production(production)
                .performanceDate(req.getPerformanceDate())
                .startTime(req.getStartTime())
                .endTime(req.getEndTime())
                .ticketPrice(req.getTicketPrice())
                .availableSeats(req.getAvailableSeats())
                .status(PerformanceStatus.DRAFT)
                .bookingUrl(req.getBookingUrl())
                .posterUrl(req.getPosterUrl())
                .notes(req.getNotes())
                .build();

        Performance saved = performanceRepository.save(p);
        return toDto(saved);
    }

    @Transactional
    public PerformanceDTO updatePerformance(Integer id, CreatePerformanceRequest req) {
        Performance p = performanceRepository.findById(id).orElseThrow(() -> new RuntimeException("演出不存在"));
        if (req.getCityId() != null) {
            City city = cityRepository.findById(req.getCityId()).orElseThrow(() -> new RuntimeException("城市不存在"));
            p.setCity(city);
        }
        if (req.getVenueId() != null) {
            Venue venue = venueRepository.findById(req.getVenueId()).orElseThrow(() -> new RuntimeException("场地不存在"));
            p.setVenue(venue);
        }
        if (req.getTroupeId() != null) {
            Troupe troupe = troupeRepository.findById(req.getTroupeId()).orElseThrow(() -> new RuntimeException("剧团不存在"));
            p.setTroupe(troupe);
        }
        if (req.getProductionId() != null) {
            Production production = productionRepository.findById(req.getProductionId()).orElseThrow(() -> new RuntimeException("剧目不存在"));
            p.setProduction(production);
        }

        p.setPerformanceDate(req.getPerformanceDate());
        p.setStartTime(req.getStartTime());
        p.setEndTime(req.getEndTime());
        p.setTicketPrice(req.getTicketPrice());
        p.setAvailableSeats(req.getAvailableSeats());
        p.setBookingUrl(req.getBookingUrl());
        p.setPosterUrl(req.getPosterUrl());
        p.setNotes(req.getNotes());

        Performance updated = performanceRepository.save(p);
        return toDto(updated);
    }

    @Transactional
    public void deletePerformance(Integer id) {
        if (!performanceRepository.existsById(id)) {
            throw new RuntimeException("演出不存在");
        }
        performanceRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<PerformanceDTO> getPerformancesByCity(Integer cityId) {
        return performanceRepository.findByCityId(cityId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PerformanceDTO> getUpcomingPerformances(int days) {
        LocalDate end = LocalDate.now().plusDays(days);
        return performanceRepository.findUpcomingPerformances(end).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PerformanceDTO> searchByProductionName(String keyword) {
        return performanceRepository.searchByProductionName(keyword).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public long countByCity(Integer cityId) {
        return performanceRepository.countByCityId(cityId);
    }

    private PerformanceDTO toDto(Performance p) {
        PerformanceDTO dto = PerformanceDTO.builder()
                .id(p.getId())
                .cityId(p.getCity() != null ? p.getCity().getId() : null)
                .cityName(p.getCity() != null ? p.getCity().getName() : null)
                .venueId(p.getVenue() != null ? p.getVenue().getId() : null)
                .venueName(p.getVenue() != null ? p.getVenue().getName() : null)
                .troupeId(p.getTroupe() != null ? p.getTroupe().getId() : null)
                .troupeName(p.getTroupe() != null ? p.getTroupe().getName() : null)
                .productionId(p.getProduction() != null ? p.getProduction().getId() : null)
                .productionName(p.getProduction() != null ? p.getProduction().getName() : null)
                .performanceDate(p.getPerformanceDate())
                .startTime(p.getStartTime())
                .endTime(p.getEndTime())
                .ticketPrice(p.getTicketPrice())
                .availableSeats(p.getAvailableSeats())
                .status(p.getStatus())
                .bookingUrl(p.getBookingUrl())
                .posterUrl(p.getPosterUrl())
                .notes(p.getNotes())
                .build();
        return dto;
    }
}
