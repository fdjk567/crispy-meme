package com.course.entity.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("课程信息")
public class CourseVO {
    @ApiModelProperty("课程名称")
    private String courseName;

    @ApiModelProperty("课程简介")
    private String intro;

    @ApiModelProperty("讲师姓名")
    private String teacherName;
}