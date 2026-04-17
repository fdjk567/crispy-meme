package com.course.entity.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("考勤信息")
public class AttendanceVO {
    @ApiModelProperty("人员姓名")
    private String userName;

    @ApiModelProperty("日期")
    private String date;

    @ApiModelProperty("状态")
    private String status;
}