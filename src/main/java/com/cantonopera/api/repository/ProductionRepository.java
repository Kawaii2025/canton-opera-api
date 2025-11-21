package com.cantonopera.api.repository;

import com.cantonopera.api.entity.Production;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 剧目数据访问接口
 */
@Repository
public interface ProductionRepository extends JpaRepository<Production, Integer> {

    /**
     * 根据剧目名称查找
     */
    List<Production> findByName(String name);

    /**
     * 模糊搜索剧目名称
     */
    List<Production> findByNameContaining(String keyword);

    /**
     * 根据剧目类型查询
     */
    List<Production> findByGenre(String genre);

    /**
     * 根据导演查询
     */
    List<Production> findByDirector(String director);

    /**
     * 根据时长范围查询
     */
    List<Production> findByDurationBetween(Integer minDuration, Integer maxDuration);

    /**
     * 查询所有剧目类型（去重）
     */
    @Query("SELECT DISTINCT p.genre FROM Production p WHERE p.genre IS NOT NULL ORDER BY p.genre")
    List<String> findAllGenres();

    /**
     * 查询所有导演（去重）
     */
    @Query("SELECT DISTINCT p.director FROM Production p WHERE p.director IS NOT NULL ORDER BY p.director")
    List<String> findAllDirectors();
}