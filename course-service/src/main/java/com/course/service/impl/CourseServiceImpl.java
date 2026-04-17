package com.course.service.impl;

import com.course.entity.dto.CourseDTO;
import com.course.entity.vo.CourseVO;
import com.course.mapper.CourseMapper;
import com.course.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseMapper courseMapper;

    @Override
    public List<CourseVO> findCourseList() {
        List<CourseDTO> dtoList = courseMapper.listCourse();
        return dtoList.stream().map(dto->{
            CourseVO vo = new CourseVO();
            BeanUtils.copyProperties(dto,vo);
            return vo;
        }).collect(Collectors.toList());
    }
}