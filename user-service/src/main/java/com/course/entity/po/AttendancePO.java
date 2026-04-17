package com.course.entity.po;

import lombok.Data;

@Data
public class AttendancePO {
    private Long id;
    private Long userId;
    private String date;
    private String status;
}