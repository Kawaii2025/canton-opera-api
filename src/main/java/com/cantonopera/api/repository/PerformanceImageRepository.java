package com.cantonopera.api.repository;

import com.cantonopera.api.entity.ImageType;
import com.cantonopera.api.entity.PerformanceImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 演出图片数据访问接口
 */
@Repository
public interface PerformanceImageRepository extends JpaRepository<PerformanceImage, Integer> {

    /**
     * 根据演出ID查询所有图片
     */
    List<PerformanceImage> findByPerformanceId(Integer performanceId);

    /**
     * 根据演出ID和图片类型查询
     */
    List<PerformanceImage> findByPerformanceIdAndImageType(Integer performanceId, ImageType imageType);

    /**
     * 根据演出ID查询图片（按显示顺序排序）
     */
    List<PerformanceImage> findByPerformanceIdOrderByDisplayOrderAsc(Integer performanceId);

    /**
     * 根据图片类型查询
     */
    List<PerformanceImage> findByImageType(ImageType imageType);

    /**
     * 删除演出的所有图片
     */
    void deleteByPerformanceId(Integer performanceId);

    /**
     * 统计演出的图片数量
     */
    long countByPerformanceId(Integer performanceId);
}