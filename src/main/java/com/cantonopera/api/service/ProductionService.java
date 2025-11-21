package com.cantonopera.api.service;

import com.cantonopera.api.entity.Production;
import com.cantonopera.api.repository.ProductionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductionService {

    private final ProductionRepository productionRepository;

    @Transactional(readOnly = true)
    public List<Production> listAll() {
        return productionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Production getById(Integer id) {
        return productionRepository.findById(id).orElseThrow(() -> new RuntimeException("剧目不存在"));
    }

    @Transactional
    public Production create(Production production) {
        return productionRepository.save(production);
    }

    @Transactional
    public Production update(Integer id, Production update) {
        Production existing = getById(id);
        if (update.getName() != null) existing.setName(update.getName());
        if (update.getDescription() != null) existing.setDescription(update.getDescription());
        if (update.getGenre() != null) existing.setGenre(update.getGenre());
        if (update.getDuration() != null) existing.setDuration(update.getDuration());
        if (update.getCastInfo() != null) existing.setCastInfo(update.getCastInfo());
        if (update.getDirector() != null) existing.setDirector(update.getDirector());
        return productionRepository.save(existing);
    }

    @Transactional
    public void delete(Integer id) {
        if (!productionRepository.existsById(id)) {
            throw new RuntimeException("剧目不存在");
        }
        productionRepository.deleteById(id);
    }
}
