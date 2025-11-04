package com.sala.trade.domain.valueobject;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * 营销活动值对象
 * @author Trae AI
 * @since 2024-05-20
 */
@Data
public class MarketingActivity {
    private Long id;
    private String name;
    private String type;
    private String rule;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;
    private String applicableScope;
    private String restrictions;
    private Integer priority;

    public MarketingActivity(Long id, String name, String type, String rule, LocalDateTime startTime, LocalDateTime endTime, String status, String applicableScope, String restrictions, Integer priority) {
        if (id == null) {
            throw new IllegalArgumentException("活动