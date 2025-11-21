package com.cantonopera.api.repository;

import com.cantonopera.api.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 场地数据访问接口
 */
@Repository
public interface VenueRepository extends JpaRepository<Venue, Integer> {

    /**
     * 根据城市ID查询场地
     */
    List<Venue> findByCityId(Integer cityId);

    /**
     * 根据城市ID查询启用的场地
     */
    List<Venue> findByCityIdAndIsActiveTrue(Integer cityId);

    /**
     * 模糊搜索场地名称
     */
    List<Venue> findByNameContaining(String keyword);

    /**
     * 根据容量范围查询场地
     */
    List<Venue> findByCapacityBetween(Integer minCapacity, Integer maxCapacity);

    /**
     * 查询所有启用的场地
     */
    List<Venue> findByIsActiveTrue();

    /**
     * 查询场地详情（立即加载城市信息）
     */
    @Query("SELECT v FROM Venue v LEFT JOIN FETCH v.city WHERE v.id = :id")
    Venue findByIdWithCity(@Param("id") Integer id);

    /**
     * 根据城市ID统计场地数量
     */
    long countByCityId(Integer cityId);
}