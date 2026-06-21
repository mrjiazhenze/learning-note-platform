package com.learning.user.controller;

import com.learning.common.dto.UserDTO;
import com.learning.common.result.Result;
import com.learning.user.dto.LoginRequest;
import com.learning.user.dto.LoginResponse;
import com.learning.user.dto.RegisterRequest;
import com.learning.user.entity.User;
import com.learning.user.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public Result<Void> register(@RequestBody RegisterRequest request) {
        userService.register(request);
        return Result.success();
    }

    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = userService.login(request);
        return Result.success(response);
    }

    @GetMapping("/info/{id}")
    public Result<UserDTO> info(@PathVariable Long id) {
        User user = userService.getById(id);
        if (user == null) {
            return Result.failed("用户不存在");
        }
        UserDTO dto = new UserDTO();
        BeanUtils.copyProperties(user, dto);
        return Result.success(dto);
    }
}
