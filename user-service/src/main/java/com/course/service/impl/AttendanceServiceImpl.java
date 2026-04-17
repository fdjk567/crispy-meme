package com.course.service.impl;

import com.course.entity.dto.AttendanceDTO;
import com.course.entity.vo.AttendanceVO;
import com.course.mapper.AttendanceMapper;
import com.course.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceMapper attendanceMapper;

    @Override
    public List<AttendanceVO> findAttendanceList() {
        List<AttendanceDTO> dtoList = attendanceMapper.listAttendance();
        return dtoList.stream().map(dto->{
            AttendanceVO vo = new AttendanceVO();
            BeanUtils.copyProperties(dto,vo);
            return vo;
        }).collect(Collectors.toList());
    }
}