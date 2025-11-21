package com.cantonopera.api.repository;

import com.cantonopera.api.entity.Performance;
import com.cantonopera.api.entity.PerformanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 演出数据访问接口（核心）
 */
@Repository
public interface PerformanceRepository extends JpaRepository<Performance, Integer> {

    // ========== 基础查询 ==========

    /**
     * 根据城市ID查询演出
     */
    List<Performance> findByCityId(Integer cityId);

    /**
     * 根据场地ID查询演出
     */
    List<Performance> findByVenueId(Integer venueId);

    /**
     * 根据剧团ID查询演出
     */
    List<Performance> findByTroupeId(Integer troupeId);

    /**
     * 根据剧目ID查询演出
     */
    List<Performance> findByProductionId(Integer productionId);

    /**
     * 根据状态查询演出
     */
    List<Performance> findByStatus(PerformanceStatus status);

    // ========== 日期相关查询 ==========

    /**
     * 根据演出日期查询
     */
    List<Performance> findByPerformanceDate(LocalDate date);

    /**
     * 根据日期范围查询演出
     */
    List<Performance> findByPerformanceDateBetween(LocalDate startDate, LocalDate endDate);

    /**
     * 查询指定日期之后的演出
     */
    List<Performance> findByPerformanceDateAfter(LocalDate date);

    /**
     * 查询指定日期之前的演出
     */
    List<Performance> findByPerformanceDateBefore(LocalDate date);

    // ========== 组合查询 ==========

    /**
     * 根据城市和状态查询演出
     */
    List<Performance> findByCityIdAndStatus(Integer cityId, PerformanceStatus status);

    /**
     * 根据城市和日期范围查询演出
     */
    List<Performance> findByCityIdAndPerformanceDateBetween(
            Integer cityId, LocalDate startDate, LocalDate endDate);

    /**
     * 根据状态和日期范围查询演出
     */
    List<Performance> findByStatusAndPerformanceDateBetween(
            PerformanceStatus status, LocalDate startDate, LocalDate endDate);

    // ========== 复杂查询（使用 JPQL） ==========

    /**
     * 查询演出详情（立即加载所有关联数据）
     * 解决 N+1 查询问题
     */
    @Query("SELECT p FROM Performance p " +
            "LEFT JOIN FETCH p.city " +
            "LEFT JOIN FETCH p.venue " +
            "LEFT JOIN FETCH p.troupe " +
            "LEFT JOIN FETCH p.production " +
            "WHERE p.id = :id")
    Optional<Performance> findByIdWithDetails(@Param("id") Integer id);

    /**
     * 查询所有演出并立即加载关联数据
     */
    @Query("SELECT DISTINCT p FROM Performance p " +
            "LEFT JOIN FETCH p.city " +
            "LEFT JOIN FETCH p.venue " +
            "LEFT JOIN FETCH p.troupe " +
            "LEFT JOIN FETCH p.production")
    List<Performance> findAllWithDetails();

    /**
     * 查询即将演出（未来指定天数内）
     */
    @Query("SELECT p FROM Performance p " +
            "WHERE p.status = 'PUBLISHED' " +
            "AND p.performanceDate BETWEEN CURRENT_DATE AND :endDate " +
            "ORDER BY p.performanceDate ASC, p.startTime ASC")
    List<Performance> findUpcomingPerformances(@Param("endDate") LocalDate endDate);

    /**
     * 查询热门演出（按可售座位数排序）
     */
    @Query("SELECT p FROM Performance p " +
            "WHERE p.status = 'PUBLISHED' " +
            "AND p.performanceDate >= CURRENT_DATE " +
            "ORDER BY p.availableSeats DESC")
    List<Performance> findPopularPerformances();

    /**
     * 根据城市查询即将演出
     */
    @Query("SELECT p FROM Performance p " +
            "LEFT JOIN FETCH p.city " +
            "LEFT JOIN FETCH p.venue " +
            "LEFT JOIN FETCH p.troupe " +
            "LEFT JOIN FETCH p.production " +
            "WHERE p.city.id = :cityId " +
            "AND p.status = 'PUBLISHED' " +
            "AND p.performanceDate >= CURRENT_DATE " +
            "ORDER BY p.performanceDate ASC, p.startTime ASC")
    List<Performance> findUpcomingPerformancesByCity(@Param("cityId") Integer cityId);

    /**
     * 搜索演出（根据剧目名称）
     */
    @Query("SELECT p FROM Performance p " +
            "LEFT JOIN FETCH p.production prod " +
            "WHERE LOWER(prod.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Performance> searchByProductionName(@Param("keyword") String keyword);

    // ========== 统计查询 ==========

    /**
     * 统计城市的演出数量
     */
    long countByCityId(Integer cityId);

    /**
     * 统计指定状态的演出数量
     */
    long countByStatus(PerformanceStatus status);

    /**
     * 统计指定日期范围内的演出数量
     */
    long countByPerformanceDateBetween(LocalDate startDate, LocalDate endDate);

    /**
     * 统计剧团的演出次数
     */
    @Query("SELECT COUNT(p) FROM Performance p WHERE p.troupe.id = :troupeId")
    long countByTroupeId(@Param("troupeId") Integer troupeId);

    /**
     * 统计剧目的演出次数
     */
    @Query("SELECT COUNT(p) FROM Performance p WHERE p.production.id = :productionId")
    long countByProductionId(@Param("productionId") Integer productionId);
}