package com.course.service.impl;

import com.course.entity.dto.UserDTO;
import com.course.entity.vo.UserVO;
import com.course.mapper.UserMapper;
import com.course.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    @Override
    public List<UserVO> findUserList() {
        List<UserDTO> dtoList = userMapper.listUser();
        return dtoList.stream().map(dto->{
            UserVO vo = new UserVO();
            BeanUtils.copyProperties(dto,vo);
            return vo;
        }).collect(Collectors.toList());
    }
}