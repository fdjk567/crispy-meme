package com.course.controller;

import com.course.entity.vo.AttendanceVO;
import com.course.service.AttendanceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/attendance")
@RequiredArgsConstructor
@Api(tags = "考勤管理")
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping("/list")
    @ApiOperation("查询考勤（只返回姓名、日期、状态）")
    public List<AttendanceVO> attendanceList() {
        return attendanceService.findAttendanceList();
    }
}