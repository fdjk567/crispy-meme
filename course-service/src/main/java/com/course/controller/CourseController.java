package com.course.controller;

import com.course.entity.vo.CourseVO;
import com.course.service.CourseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/course")
@RequiredArgsConstructor
@Api(tags = "课程管理")
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/list")
    @ApiOperation("查询课程（只返回名称、简介、讲师）")
    public List<CourseVO> courseList() {
        return courseService.findCourseList();
    }
}