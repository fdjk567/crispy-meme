package com.course.controller;

import com.course.entity.vo.UserVO;
import com.course.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Api(tags = "人员管理")
public class UserController {

    private final UserService userService;

    @GetMapping("/list")
    @ApiOperation("查询人员列表（只返回姓名、部门、职位）")
    public List<UserVO> userList() {
        return userService.findUserList();
    }
}