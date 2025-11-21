package com.cantonopera.api.service;

import com.cantonopera.api.entity.City;
import com.cantonopera.api.entity.Troupe;
import com.cantonopera.api.repository.CityRepository;
import com.cantonopera.api.repository.TroupeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TroupeService {

    private final TroupeRepository troupeRepository;
    private final CityRepository cityRepository;

    @Transactional(readOnly = true)
    public List<Troupe> listByCity(Integer cityId) {
        return troupeRepository.findByCityIdAndIsActiveTrue(cityId);
    }

    @Transactional(readOnly = true)
    public Troupe getById(Integer id) {
        return troupeRepository.findById(id).orElseThrow(() -> new RuntimeException("剧团不存在"));
    }

    @Transactional
    public Troupe create(Integer cityId, Troupe troupe) {
        City city = cityRepository.findById(cityId).orElseThrow(() -> new RuntimeException("城市不存在"));
        troupe.setCity(city);
        return troupeRepository.save(troupe);
    }

    @Transactional
    public Troupe update(Integer id, Troupe update) {
        Troupe existing = getById(id);
        if (update.getName() != null) existing.setName(update.getName());
        if (update.getDescription() != null) existing.setDescription(update.getDescription());
        if (update.getContactPhone() != null) existing.setContactPhone(update.getContactPhone());
        if (update.getContactEmail() != null) existing.setContactEmail(update.getContactEmail());
        if (update.getEstablishedYear() != null) existing.setEstablishedYear(update.getEstablishedYear());
        if (update.getIsActive() != null) existing.setIsActive(update.getIsActive());
        return troupeRepository.save(existing);
    }

    @Transactional
    public void delete(Integer id) {
        if (!troupeRepository.existsById(id)) {
            throw new RuntimeException("剧团不存在");
        }
        troupeRepository.deleteById(id);
    }
}
