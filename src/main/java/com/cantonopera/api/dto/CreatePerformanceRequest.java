package com.cantonopera.api.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * 创建/更新演出的请求 DTO，包含常用校验注解
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatePerformanceRequest {

    @NotNull(message = "城市ID不能为空")
    private Integer cityId;

    @NotNull(message = "场地ID不能为空")
    private Integer venueId;

    @NotNull(message = "剧团ID不能为空")
    private Integer troupeId;

    @NotNull(message = "剧目ID不能为空")
    private Integer productionId;

    @NotNull(message = "演出日期不能为空")
    @Future(message = "演出日期必须是未来日期")
    private LocalDate performanceDate;

    @NotNull(message = "开始时间不能为空")
    private LocalTime startTime;

    private LocalTime endTime;

    @DecimalMin(value = "0.0", inclusive = true, message = "票价不能为负数")
    private BigDecimal ticketPrice;

    @Min(value = 0, message = "座位数不能为负数")
    private Integer availableSeats;

    @Size(max = 500, message = "bookingUrl 不能超过500字符")
    private String bookingUrl;

    @Size(max = 500, message = "posterUrl 不能超过500字符")
    private String posterUrl;

    private String notes;
}
