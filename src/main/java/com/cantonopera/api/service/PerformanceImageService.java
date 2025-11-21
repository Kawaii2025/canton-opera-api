package com.cantonopera.api.service;

import com.cantonopera.api.entity.Performance;
import com.cantonopera.api.entity.PerformanceImage;
import com.cantonopera.api.repository.PerformanceImageRepository;
import com.cantonopera.api.repository.PerformanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PerformanceImageService {

    private final PerformanceImageRepository imageRepository;
    private final PerformanceRepository performanceRepository;

    @Transactional(readOnly = true)
    public List<PerformanceImage> listByPerformance(Integer performanceId) {
        return imageRepository.findByPerformanceIdOrderByDisplayOrderAsc(performanceId);
    }

    @Transactional
    public PerformanceImage addImage(Integer performanceId, PerformanceImage image) {
        Performance p = performanceRepository.findById(performanceId).orElseThrow(() -> new RuntimeException("演出不存在"));
        image.setPerformance(p);
        return imageRepository.save(image);
    }

    @Transactional
    public void deleteImage(Integer id) {
        if (!imageRepository.existsById(id)) {
            throw new RuntimeException("图片不存在");
        }
        imageRepository.deleteById(id);
    }

    @Transactional
    public void deleteByPerformance(Integer performanceId) {
        imageRepository.deleteByPerformanceId(performanceId);
    }
}
