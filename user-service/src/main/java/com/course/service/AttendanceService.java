package com.course.service;

import com.course.entity.vo.AttendanceVO;
import java.util.List;

public interface AttendanceService {
    List<AttendanceVO> findAttendanceList();
}