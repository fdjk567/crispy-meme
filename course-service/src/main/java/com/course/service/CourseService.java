package com.course.service;

import com.course.entity.vo.CourseVO;
import java.util.List;

public interface CourseService {
    List<CourseVO> findCourseList();
}