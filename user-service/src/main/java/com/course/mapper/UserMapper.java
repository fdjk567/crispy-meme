package com.course.mapper;

import com.course.entity.dto.UserDTO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UserMapper {
    List<UserDTO> listUser();
}