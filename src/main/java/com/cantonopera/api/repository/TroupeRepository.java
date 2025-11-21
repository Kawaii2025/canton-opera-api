package com.cantonopera.api.repository;

import com.cantonopera.api.entity.Troupe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 剧团数据访问接口
 */
@Repository
public interface TroupeRepository extends JpaRepository<Troupe, Integer> {

    /**
     * 根据剧团名称查找
     */
    Optional<Troupe> findByName(String name);

    /**
     * 根据城市ID查询剧团
     */
    List<Troupe> findByCityId(Integer cityId);

    /**
     * 查询所有启用的剧团
     */
    List<Troupe> findByIsActiveTrue();

    /**
     * 根据城市ID查询启用的剧团
     */
    List<Troupe> findByCityIdAndIsActiveTrue(Integer cityId);

    /**
     * 模糊搜索剧团名称
     */
    List<Troupe> findByNameContaining(String keyword);

    /**
     * 根据成立年份范围查询
     */
    List<Troupe> findByEstablishedYearBetween(Integer startYear, Integer endYear);

    /**
     * 查询剧团详情（立即加载城市信息）
     */
    @Query("SELECT t FROM Troupe t LEFT JOIN FETCH t.city WHERE t.id = :id")
    Troupe findByIdWithCity(@Param("id") Integer id);

    /**
     * 检查剧团名称是否存在
     */
    boolean existsByName(String name);
}