package com.cantonopera.api.repository;

import com.cantonopera.api.entity.AuditLog;
import com.cantonopera.api.entity.AuditOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 审计日志数据访问接口
 */
@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Integer> {

    /**
     * 根据用户ID查询日志
     */
    List<AuditLog> findByUserId(Integer userId);

    /**
     * 根据表名查询日志
     */
    List<AuditLog> findByTableName(String tableName);

    /**
     * 根据操作类型查询日志
     */
    List<AuditLog> findByOperation(AuditOperation operation);

    /**
     * 根据表名和记录ID查询日志
     */
    List<AuditLog> findByTableNameAndRecordId(String tableName, Integer recordId);

    /**
     * 根据时间范围查询日志
     */
    List<AuditLog> findByCreatedAtBetween(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 根据用户和操作类型查询日志
     */
    List<AuditLog> findByUserIdAndOperation(Integer userId, AuditOperation operation);

    /**
     * 查询最近的日志（按时间倒序）
     */
    List<AuditLog> findTop100ByOrderByCreatedAtDesc();

    /**
     * 统计用户的操作次数
     */
    long countByUserId(Integer userId);

    /**
     * 统计指定表的操作次数
     */
    long countByTableName(String tableName);
}