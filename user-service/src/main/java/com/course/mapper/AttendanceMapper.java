package com.course.mapper;

import com.course.entity.dto.AttendanceDTO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface AttendanceMapper {
    List<AttendanceDTO> listAttendance();
}