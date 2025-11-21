package com.cantonopera.api.service;

import com.cantonopera.api.entity.AuditLog;
import com.cantonopera.api.entity.AuditOperation;
import com.cantonopera.api.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    @Transactional(readOnly = true)
    public List<AuditLog> listRecent(int limit) {
        // repository has a method to get top 100; caller can trim if needed
        return auditLogRepository.findTop100ByOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public List<AuditLog> findByUser(Integer userId) {
        return auditLogRepository.findByUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<AuditLog> findByTable(String tableName) {
        return auditLogRepository.findByTableName(tableName);
    }

    @Transactional(readOnly = true)
    public List<AuditLog> findByOperation(AuditOperation op) {
        return auditLogRepository.findByOperation(op);
    }

    @Transactional
    public AuditLog save(AuditLog log) {
        return auditLogRepository.save(log);
    }
}
