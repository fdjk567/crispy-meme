package com.course.service;

import com.course.entity.vo.UserVO;
import java.util.List;

public interface UserService {
    List<UserVO> findUserList();
}