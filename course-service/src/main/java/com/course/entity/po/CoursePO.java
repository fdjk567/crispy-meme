package com.course.entity.po;

import lombok.Data;

@Data
public class CoursePO {
    private Long id;
    private String courseName;
    private String intro;
    private Long teacherId;
}