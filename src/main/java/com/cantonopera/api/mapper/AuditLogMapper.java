package com.cantonopera.api.mapper;

import com.cantonopera.api.dto.AuditLogDTO;
import com.cantonopera.api.entity.AuditLog;
import org.springframework.stereotype.Component;

@Component
public class AuditLogMapper {

    public AuditLogDTO toDto(AuditLog a) {
        if (a == null) return null;
        return AuditLogDTO.builder()
                .id(a.getId())
                .userId(a.getUser() != null ? a.getUser().getId() : null)
                .tableName(a.getTableName())
                .recordId(a.getRecordId())
                .operation(a.getOperation() != null ? a.getOperation().name() : null)
                .oldValues(a.getOldValues())
                .newValues(a.getNewValues())
                .createdAt(a.getCreatedAt() != null ? a.getCreatedAt().toString() : null)
                .build();
    }
}
