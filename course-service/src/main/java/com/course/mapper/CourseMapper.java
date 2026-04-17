package com.course.mapper;

import com.course.entity.dto.CourseDTO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface CourseMapper {
    List<CourseDTO> listCourse();
}