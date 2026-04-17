package com.course.entity.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("人员信息")
public class UserVO {
    @ApiModelProperty("姓名")
    private String name;

    @ApiModelProperty("部门")
    private String dept;

    @ApiModelProperty("职位")
    private String job;
}